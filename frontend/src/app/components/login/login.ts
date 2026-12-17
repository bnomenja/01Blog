import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../service/auth';
import { MatIconModule } from '@angular/material/icon';
import { HttpErrorResponse, HttpStatusCode} from '@angular/common/http';
import { error } from 'console';

@Component({
  imports: [ReactiveFormsModule, RouterLink, MatIconModule],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  private auth = inject(AuthService);
  private fb = inject(NonNullableFormBuilder);
  private router = inject(Router);
  
  email = signal('');
  password = signal('');
  message = signal('');

  showPassword = signal(false);

  loginForm = this.fb.group({
   "email" : ['', [Validators.required, Validators.email]],
    "password" : ['', Validators.required]
  })
  
  togglePassword(){
    this.showPassword.update(visible => !visible);
  }

  onSubmit(){
    if (this.loginForm.invalid){
      this.message.set('something is wrong');
      return;
    }

    const {email, password} = this.loginForm.getRawValue();

    this.auth.login(email, password).subscribe({
      next: () => this.router.navigate(["/feed"]),
      error: (err : HttpErrorResponse) => {
          if (err.status === HttpStatusCode.Unauthorized){
            this.message.set("invalid credentials")
          }
        }
    })
  }

  ngOnInit(){
    this.auth.getMe().subscribe({error :() =>{}})
  }
}