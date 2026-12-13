import { Component, inject, signal } from '@angular/core';
import { AuthService } from '../service/auth';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-register',
  styleUrl: './register.css',
  templateUrl: './register.html',
})

export class Register {
  private auth = inject(AuthService);
  private fb = inject(NonNullableFormBuilder);

  message = signal('');
  
  avatar : File | undefined;
  preview = signal<string|undefined>(undefined);

  registerForm = this.fb.group({
    username : ['', Validators.required],
    email : ['', [Validators.required, Validators.email]],
    password : ['', Validators.required]
  });


  onFileSelected(event: Event){
    const input = event.target as HTMLInputElement;
    this.avatar = input.files?.[0];

    this.preview.set(this.avatar ? URL.createObjectURL(this.avatar) : undefined)
  }


  onSubmit(){
    if (this.registerForm.invalid){
      this.message.set('something is wrong');
      return ;
    }

    const {username, email, password} = this.registerForm.getRawValue();
    const data = new FormData();

    data.append('username', username);
    data.append('email', email);
    data.append('password', password);

    if (this.avatar){
      data.append('avatar', this.avatar);
    }

    this.auth.register(data).subscribe({
      next : (user) => this.message.set(`${user.username} saved successfuly`),
      error : (err) => this.message.set(err.error.messge),
    })

  }
}
