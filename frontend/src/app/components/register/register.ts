import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../service/auth';
import { MatIconModule } from '@angular/material/icon';
import { Router, RouterLink } from '@angular/router';

@Component({
  imports: [ReactiveFormsModule, RouterLink,MatIconModule],
  selector: 'app-register',
  styleUrl: './register.css',
  templateUrl: './register.html',
})

export class Register {
  private auth = inject(AuthService);
  private fb = inject(NonNullableFormBuilder);
  private router = inject(Router);

  message = signal('');
  
  avatar : File | undefined;
  preview = signal<string|undefined>(undefined);

  showPassword = signal(false);

  registerForm = this.fb.group({
    username : ['', Validators.required],
    email : ['', [Validators.required, Validators.email]],
    password : ['', Validators.required]
  });


  onFileSelected(event: Event){
    const input = event.target as HTMLInputElement;
    this.avatar = input.files?.[0];
    this.revokePreview();

    this.preview.set(this.avatar ? URL.createObjectURL(this.avatar) : undefined)
  }


  removeAvatar(input: HTMLInputElement){
    this.revokePreview();
    this.avatar = undefined;
    this.preview.set(undefined);
    input.value = '';
  }

  togglePassword(){
    this.showPassword.update(visible => !visible);
  }

  private revokePreview(){
    const url = this.preview();
    if (url) URL.revokeObjectURL(url);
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
      next : () => this.router.navigate(['/login']),
      error : () => this.message.set('failed to register'),
    })
  }

  ngOnInit(){
    this.auth.getMe().subscribe({error :() =>{}})
  }
}