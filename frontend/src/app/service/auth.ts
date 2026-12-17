import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Service, signal } from '@angular/core';
import { catchError, Observable, of, tap } from 'rxjs';

export interface User{
    id : number,
    username: string,
    role : string,
    avatarUrl: string,
    createdAt : string
}

@Service()
export class AuthService {
    private http = inject(HttpClient)
    currentUser = signal<User | null>(null);

    register(request : FormData){
        return this.http.post("/api/auth/register",request);
    }

    login(email : string, password: string){
        const body = new HttpParams()
        .set('email', email)
        .set('password', password)

        return this.http.post("api/auth/login", body);
    }

    logout(){
        return this.http.post('/api/auth/logout', {}).pipe(
            tap(()=>this.currentUser.set(null)),
        )
    }

    getMe() : Observable<User|null>{
        return this.http.get<User>("/api/auth/me").pipe(
            tap(u => this.currentUser.set(u)),
            catchError(() => {
                this.currentUser.set(null);
                return of(null);
            })
        );
    }

}
