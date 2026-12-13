import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';

export interface UserResponse{
    id : number,
    username: string,
    role : string,
    avatar: string,
    createdAt : string
}

@Service()
export class AuthService {
    private http = inject(HttpClient)

    register(request : FormData){
        return this.http.post<UserResponse>("/api/auth/register",request);
    }
}
