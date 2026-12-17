import {TestBed} from '@angular/core/testing';
import {describe,it,expect} from 'vitest';
import {provideRouter,withComponentInputBinding} from '@angular/router';
import {RouterTestingHarness} from '@angular/router/testing';
import {ColorPicker} from './color-picker';
import {EXAMPLE_ROUTES,ColorDetailPage,PageNotFound} from './example.routes';
describe('new walkthrough examples',()=>{
 it('passes input, emits selection and derives the selected name',()=>{
  TestBed.configureTestingModule({imports:[ColorPicker]});const f=TestBed.createComponent(ColorPicker);f.detectChanges();
  const selected=()=>f.nativeElement.querySelector('[data-testid=selection]').textContent.trim();
  expect(selected()).toBe('None');f.nativeElement.querySelectorAll('app-color-card button')[1].click();f.detectChanges();expect(selected()).toBe('Green');
  const clear=Array.from(f.nativeElement.querySelectorAll('button') as NodeListOf<HTMLButtonElement>).find(b=>b.textContent?.trim()==='Clear selection');if(!clear)throw new Error('Missing Clear button');clear.click();f.detectChanges();expect(selected()).toBe('None');
 });
 it('binds route input on reuse and distinguishes item/page not-found',async()=>{
  TestBed.configureTestingModule({providers:[provideRouter(EXAMPLE_ROUTES,withComponentInputBinding())]});
  const h=await RouterTestingHarness.create();
  const first=await h.navigateByUrl('/colors/1',ColorDetailPage);expect(h.routeNativeElement?.textContent).toContain('Blue');
  const second=await h.navigateByUrl('/colors/2',ColorDetailPage);expect(second).toBe(first);expect(h.routeNativeElement?.textContent).toContain('Green');
  await h.navigateByUrl('/colors/999',ColorDetailPage);expect(h.routeNativeElement?.textContent).toContain('Item not found');
  await h.navigateByUrl('/missing',PageNotFound);expect(h.routeNativeElement?.textContent).toContain('Page not found');
 });
});
