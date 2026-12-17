import {chromium} from '@playwright/test';
const browser=await chromium.launch({channel:'msedge',headless:true});
try {
 const context=await browser.newContext();
 const page=await context.newPage();
 const writes=[];
 page.on('request',r=>{if(r.url().includes('/api/')&&r.method()==='POST')writes.push({path:new URL(r.url()).pathname,hasXsrf:!!r.headers()['x-xsrf-token']});});
 await page.goto('http://127.0.0.1:18182');
 await page.getByRole('button',{name:'Check session'}).click();
 await page.getByText('HTTP 401',{exact:true}).waitFor();
 await page.getByRole('button',{name:'Sign in',exact:true}).click();
 await page.getByText('one',{exact:true}).waitFor();
 const cookies=await context.cookies();
 if(!cookies.some(c=>c.name==='JSESSIONID'&&c.httpOnly))throw new Error('Session cookie is not HttpOnly');
 await page.reload();
 await page.getByRole('button',{name:'Check session'}).click();
 await page.getByText('one',{exact:true}).waitFor();
 await page.getByRole('button',{name:'Save note'}).click();
 await page.getByText('note saved',{exact:true}).waitFor();
 await page.getByRole('button',{name:'Sign out',exact:true}).click();
 await page.getByText('HTTP 401',{exact:true}).waitFor();
 if(writes.length!==3||writes.some(r=>!r.hasXsrf))throw new Error('Angular XSRF header missing from a mutation');
 console.log(JSON.stringify({status:'PASS',journeys:['anonymous','login','reload','protected-write','logout'],mutationHeaders:writes.map(r=>({path:r.path,hasXsrf:r.hasXsrf})),sessionCookieHttpOnly:true}));
} finally {await browser.close();}
