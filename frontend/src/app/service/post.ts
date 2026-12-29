import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { User } from './auth';

export type MediaKind = 'IMAGE' | 'VIDEO';

export interface Post{
    id: number,
    owner : User,
    description: string,
    mediaUrl: string,
    mediaKind : MediaKind,
    createdAt: string,
    liked: boolean,
    reactionsCount: number,
    commentsCount : number
}

@Service()
export class PostService {
    private http = inject(HttpClient)

    publish(data : FormData){
        return this.http.post<Post>("/api/post/create", data);
    }

    getPost(last? : Post){
        let params = new HttpParams;
        
        if (last){
            params = params.set('lastId', last.id)
            .set('lastTime', last.createdAt);
        }

        return this.http.get<Post[]>("/api/post", {params});
    }

    update(postId: number, data: FormData) {
      return this.http.put<Post>(`api/post/${postId}`, data);
    }

    delete(postId: number) {
      return this.http.delete<Post>(`api/post/${postId}`);
    }
    
}
