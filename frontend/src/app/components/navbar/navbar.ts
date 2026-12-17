import { Component, inject, output } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../service/auth';

@Component({
  imports: [RouterLink],
  selector: 'app-navbar',
  styleUrl: './navbar.css',
  templateUrl: './navbar.html',
})
export class Navbar {
  auth = inject(AuthService);
  router = inject(Router);
  reload = output<void>();
  currentUser = this.auth.currentUser;

  logout(){
    this.auth.logout().subscribe({
      next:() => this.router.navigate(["/login"]),
      error : (err) => console.error(err),
    })
  }
}
