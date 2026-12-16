import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { User } from './auth';

export type Mediakind = 'IMAGE' | 'VDEO';

export interface Post{
    id: number,
    owner : User,
    description: string,
    mediaUrl: string,
    mediakind : Mediakind,
    createdAt: string,
}

@Service()
export class PostService {
    private http = inject(HttpClient)

    publish(data : FormData){
        return this.http.post<Post>("/api/post/create", data);
    }

    getFirstPosts(){
        return this.http.get<Post[]>("/api/post");
    }

}
