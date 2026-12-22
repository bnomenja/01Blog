import { Component, inject, signal } from '@angular/core';
import { UserCard } from './user-card/user-card';
import { OtherUsers, UserService } from '../../service/users';
import { AuthService } from '../../service/auth';
import { Navbar } from '../navbar/navbar';
import { Router } from '@angular/router';

@Component({
  imports: [UserCard, Navbar],
  selector: 'app-users',
  styleUrl: './users.css',
  templateUrl: './users.html',
})
export class Users {
  auth = inject(AuthService);
  userService = inject(UserService);
  router = inject(Router);

  currentUser = this.auth.currentUser;
  users = signal<OtherUsers[]>([]);

  hasMore = signal(true);

  loadUsers() {
    if (!this.hasMore) return;

    const last = this.users().at(-1);

    this.userService.getUsers(last).subscribe({
      next: (newUsers) => {
        this.users.update(allUsers => [...allUsers, ...newUsers]);
        if (newUsers.length < 10) this.hasMore.set(false);
      },
      error: (err) => console.error(err),
    });
  }

  updateUsers(user: OtherUsers) {
    this.users.update((allUsers) =>
      allUsers.map(
        u => u.id === user.id ?
         { ...u, followed: !user.followed } :
          u
      )
    )
  }

  searchUser(){
    this.users.set([])
  }

  ngOnInit() {
    this.loadUsers();
  }
}
