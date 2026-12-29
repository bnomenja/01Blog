import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Service, signal } from '@angular/core';
import { User } from './auth';

export interface Notification {
    id : number,
    postID : number,
    origin : User,
    isread : boolean,
    createdAt : string,
}

@Service()
export class NotificationService {
    private http = inject(HttpClient);
    unreadCount = signal(0);

    public getNotifications(last? : Notification){
        let params = new HttpParams()

        if(last){
            params = params.set('lastId', last.id)
            .set('lastTime', last.createdAt);
        }

        return this.http.get<Notification[]>('/api/notification', {params});
    }

    public getNewNotification(first? : Notification){
        let params = new HttpParams()

        if(first){
            params = params.set('firstId', first.id)
            .set('firstTime', first.createdAt);
        }

        return this.http.get<Notification[]>('/api/notification/new', {params});
    }

    public getCount(){
        return this.http.get<number>('/api/notification/count');
    }

    public toggleRead(notifId : number){
        return this.http.post<void>(`/api/notification/${notifId}`,{});
    }
}
