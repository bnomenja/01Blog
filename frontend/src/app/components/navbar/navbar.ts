import { Component, inject, output } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { AuthService } from '../../service/auth';
import { NotificationService } from '../../service/notification';
import { catchError, EMPTY, switchMap, timer } from 'rxjs';
import { count } from 'console';

@Component({
  imports: [RouterLink],
  selector: 'app-navbar',
  styleUrl: './navbar.css',
  templateUrl: './navbar.html',
})
export class Navbar {
  auth = inject(AuthService);
  notificationService = inject(NotificationService);
  router = inject(Router);
  reload = output<void>();
  
  currentUser = this.auth.currentUser;
  unreadCount = this.notificationService.unreadCount;

  constructor(){
    timer(0, 30000).pipe(
      switchMap(()=> this.notificationService.getCount().pipe(catchError(()=> EMPTY))),
      takeUntilDestroyed()
    ).subscribe(count => this.unreadCount.set(count));
  }

  logout(){
    this.auth.logout().subscribe({
      next:() => this.router.navigate(["/login"]),
      error : (err) => console.error(err),
    })
  }
}
