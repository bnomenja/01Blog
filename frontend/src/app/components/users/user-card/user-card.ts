import { Component, inject, input, output } from '@angular/core';
import { OtherUsers, UserService } from '../../../service/users';
import { RouterLink } from '@angular/router';

@Component({
  imports: [RouterLink],
  selector: 'app-user-card',
  styleUrl: './user-card.css',
  templateUrl: './user-card.html',
})
export class UserCard {
  user = input.required<OtherUsers>();
  userService = inject(UserService);
  changedFollow = output<void>()

  changeFollow(){
    const req = this.user().followed ?
      this.userService.unFollow(this.user().id) :
      this.userService.follow(this.user().id);

    req.subscribe({
      next: () => this.changedFollow.emit(),
      error: (err) => console.error(err),
    })
  }
}
