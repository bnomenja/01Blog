import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../service/auth';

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

    data.append('username', username.trim());
    data.append('email', email.trim());
    data.append('password', password.trim());

    if (this.avatar){
      data.append('avatar', this.avatar);
    }

    this.auth.register(data).subscribe({
      next : () => this.message.set('saved successfuly'),
      error : () => this.message.set('failed to register'),
    })

  }
}
