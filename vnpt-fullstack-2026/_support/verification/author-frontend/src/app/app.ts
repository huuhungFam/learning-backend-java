import {Component, inject, signal} from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import {switchMap} from 'rxjs';
@Component({selector:'app-root',template:`<h1>Author verification</h1><button (click)="check()">Check session</button><button (click)="login()">Sign in</button><button (click)="save()">Save note</button><button (click)="logout()">Sign out</button><p>{{status()}}</p>`})
export class App {
 readonly status=signal('not started');
 private readonly http=inject(HttpClient);
 check(){this.http.get<{name:string}>('/api/auth/me').subscribe({next:v=>this.status.set(v.name),error:e=>this.status.set('HTTP '+e.status)});}
 login(){this.http.get('/api/auth/csrf').pipe(switchMap(()=>this.http.post('/api/auth/login',new HttpParams().set('username','one').set('password','demo-one-only'))),switchMap(()=>this.http.get('/api/auth/csrf'))).subscribe({next:()=>this.check(),error:e=>this.status.set('HTTP '+e.status)});}
 save(){this.http.post('/api/notes',{body:'browser author note'}).subscribe({next:()=>this.status.set('note saved'),error:e=>this.status.set('HTTP '+e.status)});}
 logout(){this.http.post('/api/auth/logout',{}).subscribe({next:()=>this.check(),error:e=>this.status.set('HTTP '+e.status)});}
}
