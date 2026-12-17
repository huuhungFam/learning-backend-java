from pathlib import Path
import json, subprocess, urllib.request, urllib.parse, urllib.error, http.cookiejar, time, uuid, os

base=Path(__file__).resolve().parent
front=base/'author-frontend'
results={ 'cases':[], 'tools':{}, 'scope':'isolated author fixtures; no learner progress' }
processes=[]
container_id=None
label='vnpt-course-author-'+uuid.uuid4().hex[:10]
def run(args,cwd=None,log=None,timeout=180):
    out=subprocess.run(args,cwd=cwd,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,encoding='utf-8',errors='replace',timeout=timeout)
    if log:(base/log).write_text(out.stdout,encoding='utf-8')
    if out.returncode:raise RuntimeError(str(args[:3])+': '+out.stdout[-2000:])
    return out.stdout.strip()
def request(opener,path,method='GET',data=None,headers=None):
    req=urllib.request.Request('http://127.0.0.1:18182'+path,data=data,method=method,headers=headers or {})
    try:
        with opener.open(req,timeout=15) as r:return r.status,r.read()
    except urllib.error.HTTPError as e:return e.code,e.read()
def expect(name,actual,expected):
    if actual!=expected:raise AssertionError(f'{name}: {actual} != {expected}')
    results['cases'].append({'name':name,'status':'PASS'})
def client():
    jar=http.cookiejar.CookieJar()
    return urllib.request.build_opener(urllib.request.HTTPCookieProcessor(jar)),jar
def csrf(opener,jar):
    status,_=request(opener,'/api/auth/csrf')
    expect('csrf endpoint',status,200)
    values=[c.value for c in jar if c.name=='XSRF-TOKEN']
    if not values:raise AssertionError('No XSRF cookie')
    return values[-1]
def login(opener,jar,user,password):
    token=csrf(opener,jar)
    return request(opener,'/api/auth/login','POST',urllib.parse.urlencode({'username':user,'password':password}).encode(),{'Content-Type':'application/x-www-form-urlencoded','X-XSRF-TOKEN':token})[0]
try:
    results['tools']['angular_build']=run(['node','node_modules/@angular/cli/bin/ng.js','build'],cwd=front,log='angular-build.log')[-600:]
    results['tools']['angular_tests']=run(['node','node_modules/@angular/cli/bin/ng.js','test','--watch=false'],cwd=front,log='angular-test.log')[-1200:]
    container_id=run(['docker','run','--rm','-d','--name',label,'--label','course.author.verify='+label,'-p','127.0.0.1:55439:5432','-e','POSTGRES_DB=course_author_verify','-e','POSTGRES_USER=course_author','-e','POSTGRES_PASSWORD=author-local-demo-only','postgres:19.0'],timeout=240).splitlines()[-1]
    for _ in range(80):
        ready=subprocess.run(['docker','exec',container_id,'pg_isready','-h','127.0.0.1','-U','course_author','-d','course_author_verify'],capture_output=True)
        if ready.returncode==0:break
        time.sleep(.3)
    else:raise RuntimeError('PostgreSQL not ready')
    for cmd,cwd,name in [(['java','-Duser.timezone=UTC','-jar','target/smoke-1.0.0.jar'],base/'smoke-backend','backend-server.log'),(['node','node_modules/@angular/cli/bin/ng.js','serve','--host','127.0.0.1','--port','18182','--proxy-config','proxy.conf.json'],front,'frontend-server.log')]:
        log=(base/name).open('w',encoding='utf-8')
        process=subprocess.Popen(cmd,cwd=cwd,stdout=log,stderr=subprocess.STDOUT,creationflags=subprocess.CREATE_NO_WINDOW if os.name=='nt' else 0)
        processes.append((process,log))
    one,jar1=client()
    for _ in range(160):
        if any(proc.poll() is not None for proc,log in processes):raise RuntimeError('A verification server exited; inspect server logs')
        try:
            status,_=request(one,'/api/auth/csrf')
            if status==200:break
        except (OSError,urllib.error.URLError):pass
        time.sleep(.3)
    else:raise RuntimeError('Application/proxy not ready')
    expect('GET anonymous through dev proxy',request(one,'/api/auth/me')[0],401)
    expect('mutation without CSRF',request(one,'/api/notes','POST',b'{"body":"demo"}',{'Content-Type':'application/json'})[0],403)
    expect('wrong password',login(one,jar1,'one','wrong'),401)
    expect('form login',login(one,jar1,'one','demo-one-only'),200)
    expect('authenticated me',request(one,'/api/auth/me')[0],200)
    token=csrf(one,jar1)
    status,body=request(one,'/api/notes','POST',b'{"body":"author note"}',{'Content-Type':'application/json','X-XSRF-TOKEN':token})
    expect('create via proxy, session and fresh CSRF',status,201)
    note_id=json.loads(body)['id']
    expect('read own note',request(one,f'/api/notes/{note_id}')[0],200)
    two,jar2=client()
    expect('second user login',login(two,jar2,'two','demo-two-only'),200)
    expect('object ownership denial',request(two,f'/api/notes/{note_id}')[0],404)
    expect('logout with CSRF',request(one,'/api/auth/logout','POST',b'',{'X-XSRF-TOKEN':token})[0],204)
    expect('GET after logout',request(one,'/api/auth/me')[0],401)
    results['browser']=json.loads(run(['node','e2e.mjs'],cwd=front,log='browser-e2e.log'))
    expect('real browser Angular session/CSRF journey',results['browser']['status'],'PASS')
    sql='SELECT count(*) FROM author_notes;'
    count=run(['docker','exec',container_id,'psql','-U','course_author','-d','course_author_verify','-tAc',sql])
    expect('PostgreSQL persisted HTTP and browser notes',count,'2')
    results['tools']['postgres']=run(['docker','exec',container_id,'postgres','--version'])
    results['status']='PASS'
except Exception as e:
    results['status']='FAILED'
    results['error']=str(e)
    if container_id:
        logs=subprocess.run(['docker','logs',container_id],capture_output=True,text=True,encoding='utf-8',errors='replace')
        (base/'postgres-server.log').write_text(logs.stdout+logs.stderr,encoding='utf-8')
finally:
    for proc,log in reversed(processes):
        if proc.poll() is None:
            if os.name=='nt':subprocess.run(['taskkill','/PID',str(proc.pid),'/T','/F'],capture_output=True)
            else:proc.terminate()
        log.close()
    if container_id:
        inspected=subprocess.run(['docker','inspect','--format','{{ index .Config.Labels "course.author.verify" }}',container_id],capture_output=True,text=True)
        if inspected.stdout.strip()==label:subprocess.run(['docker','stop',container_id],capture_output=True)
        else:results['cleanup']='label mismatch; no stop attempted'
    (base/'runtime-results.json').write_text(json.dumps(results,ensure_ascii=False,indent=2),encoding='utf-8')
print(json.dumps({'status':results.get('status'),'cases':len(results['cases']),'error':results.get('error')},ensure_ascii=True))
raise SystemExit(results.get('status')!='PASS')
