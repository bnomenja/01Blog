import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../service/auth';
import { error } from 'console';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  private auth = inject(AuthService);
  private fb = inject(NonNullableFormBuilder);
  
  email = signal('');
  password = signal('');
  message = signal('');

  loginForm = this.fb.group({
   "email" : ['', [Validators.required, Validators.email]],
    "password" : ['', Validators.required]
  })
  
  onSubmit(){
    if (this.loginForm.invalid){
      this.message.set('something is wrong');
      return;
    }

    const {email, password} = this.loginForm.getRawValue();

    this.auth.login(email, password).subscribe({
      next: () => this.message.set('logged in succesfuly'),
      error: (err) => {if (err.status == 401) this.message.set("invalid credentials")}
    })
  }
}
