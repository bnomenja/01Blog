import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Post } from './post';

export interface UserProfile{
    id : number,
    username: string,
    avatarUrl: string,
    createdAt : string
    followed : boolean,
    followerCount: number,
    followedCount: number,
}

@Service()
export class ProfileService {
    private http = inject(HttpClient);

    getProfile(username: String){
        return this.http.get<UserProfile>(`/api/profile/${username}`);
    }

    getUserPosts(username? : string, last? : Post){
        let params = new HttpParams;

        if (last){
            params = params.set('lastTime', last.createdAt)
            .set('lastId', last.id);
        }

        return this.http.get<Post[]>(`/api/profile/post/${username}`, {params});
    }
}
