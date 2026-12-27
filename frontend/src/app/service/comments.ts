import { inject, Service } from '@angular/core';
import { OtherUsers } from './users';
import { HttpClient, HttpParams } from '@angular/common/http';

export interface Comment{
    id : number,
    owner: OtherUsers,
    createdAt : string,
    content : string
}

@Service()
export class CommentService {
    private http = inject(HttpClient);

    createComment(postId : number, content : string){
        const body = new HttpParams()
        .set('postId', postId)
        .set('content', content);

        return this.http.post<Comment>('/api/comment/create', body)
    }

    getComments(postId : number, last? : Comment){
        let params = new HttpParams().set('postId', postId);

        if (last){
            params = params.set('lastId', last.id)
            .set('lastTime', last.createdAt);
        }

        return this.http.get<Comment[]>('/api/comment', {params});
    }

    getCommentsCount(postId: number) {
      return this.http.get<number>('/api/comment/count', { params: { postId } });
    }
}
