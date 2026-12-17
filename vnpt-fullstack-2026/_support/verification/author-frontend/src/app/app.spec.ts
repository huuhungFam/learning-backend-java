import {TestBed} from '@angular/core/testing';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting,HttpTestingController} from '@angular/common/http/testing';
import {describe,it,expect,afterEach,beforeEach} from 'vitest';
import {App} from './app';
describe('session view',()=>{
 beforeEach(()=>TestBed.configureTestingModule({imports:[App],providers:[provideHttpClient(),provideHttpClientTesting()]}));
 afterEach(()=>TestBed.inject(HttpTestingController).verify());
 it('shows a user',()=>{const f=TestBed.createComponent(App);f.componentInstance.check();TestBed.inject(HttpTestingController).expectOne('/api/auth/me').flush({name:'one'});f.detectChanges();expect(f.nativeElement.textContent).toContain('one');});
 it('shows unauthenticated status',()=>{const f=TestBed.createComponent(App);f.componentInstance.check();TestBed.inject(HttpTestingController).expectOne('/api/auth/me').flush({}, {status:401,statusText:'Unauthorized'});f.detectChanges();expect(f.nativeElement.textContent).toContain('HTTP 401');});
});
