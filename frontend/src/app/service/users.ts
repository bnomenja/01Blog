import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Service } from '@angular/core';

export interface OtherUsers{
    id : number,
    username: string,
    followed : boolean,
    avatarUrl: string,
    createdAt : string
}

@Service()
export class UserService {
    http = inject(HttpClient);
    
    getUsers(last? : OtherUsers){
        let params = new HttpParams;

        if(last){
            params = params.append('lastId', last.id);
        }

        return this.http.get<OtherUsers[]>('/api/users', {params});
    }

    follow(id : number){
        return this.http.post<void>(`/api/users/${id}/follow`,{});
    }

    unFollow(id : number){
        return this.http.delete<void>(`/api/users/${id}/follow`);
    }
}
