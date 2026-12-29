import { Component, inject, OnInit, signal } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Notification, NotificationService } from '../../../service/notification';
import { NotificationCard } from '../notification-card/notification-card';
import { Navbar } from '../../navbar/navbar';
import { MatIcon } from '@angular/material/icon';

@Component({
  imports: [Navbar, NotificationCard, MatIcon],
  selector: 'app-feed',
  styleUrl: './feed.css',
  templateUrl: './feed.html',
})
export class NotificationFeed {
  private notificationService = inject(NotificationService);
  private snackBar = inject(MatSnackBar);

  notifications = signal<Notification[]>([]);
  hasMore = signal(true);
  
  refresh() {    
    this.notificationService.getCount().subscribe({
      next: (count) => this.notificationService.unreadCount.set(count),
      error: (err) => console.error(err),
    });
    
    if (!this.notifications().length) {
      this.hasMore.set(true);
      this.loadNotif(true);
      return;
    }
    
    this.loadNewer();
  }
  
  loadNotif(fromRefresh = false) {
    if (!this.hasMore()) return;

    const last = this.notifications().at(-1);
    
    this.notificationService.getNotifications(last).subscribe({
      next: (newNotifs) => {
        this.notifications.update(all => [...all, ...newNotifs]);
        this.hasMore.set(newNotifs.length === 10);

        if (fromRefresh && !newNotifs.length){
          this.snackBar.open('No new notifications yet.', 'OK', { duration: 3000 });
        }
      },
      error: (err) => {
        console.error(err);
      },
    });
  }
  
  loadNewer() {    
    const first = this.notifications().at(0);

    this.notificationService.getNewNotification(first).subscribe({
      next: (newer) => {
        this.notifications.update(all => [...[...newer].reverse(), ...all]);
      },
      error: (err) => {
        console.error(err);
      },
    });
  }
  
  toggleRead(notification: Notification) {
    this.notificationService.toggleRead(notification.id).subscribe({
      next: () => {
        this.notifications.update(all =>
          all.map(n => 
            n.id === notification.id ? 
            { ...n,
              isread: !n.isread 
            } :
            n
          ));
          this.notificationService.unreadCount.update(
            count => notification.isread ? count + 1 : Math.max(0, count - 1));
          },
          error: (err) => console.error(err),
    });
  }

  ngOnInit() {
    this.loadNotif();
  }
}