import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';

@Service()
export class ReactionService {
    private http = inject(HttpClient);

    addReaction(postId : number){
        return this.http.post<void>(`/api/reaction/posts/${postId}`,{});
    }

    removeReaction(postId : number){
        return this.http.delete<void>(`/api/reaction/posts/${postId}`);
    }
}
