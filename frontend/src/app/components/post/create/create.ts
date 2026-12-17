import { Component, inject,output, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { Post, PostService } from '../../../service/post';
import { HttpErrorResponse, HttpStatusCode } from '@angular/common/http';
import { Router } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';

@Component({
  imports: [ReactiveFormsModule, MatIconModule],
  selector: 'app-create',
  styleUrl: './create.css',
  templateUrl: './create.html',
})
export class Create {
  private postService = inject(PostService);
  private router = inject(Router);

  description = signal('');
  media : File | null = null;
  message = signal('');

  postCreated = output<Post>();
  canceled = output<void>();
  
  preview = signal<string|null>(null);
  isvideo = signal(false)

  onDescriptionChange(event: Event){
    const textarea = event.target as HTMLTextAreaElement;
    this.description.set(textarea.value);
  }

  onFileSelected(event: Event){
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if(!file) return

    this.revokPreview();

    this.media = file;
    this.isvideo.set(file.type.startsWith('video/'));
    this.preview.set(URL.createObjectURL(file));
  }

  onRemoveFile() {
    this.revokPreview();
    this.preview.set(null);
    this.isvideo.set(false);
    this.media = null;
  }

  revokPreview(){
    const old = this.preview();
    if(old) URL.revokeObjectURL(old);
  }

  onSubmit(){
    const trimedDescprition = this.description().trim();
    if (trimedDescprition.length < 10 || trimedDescprition.length >500){
      this.message.set('descrpition is mandatory');
      return;
    }

    const data = new FormData;
    data.append('description', trimedDescprition);
    
    if (this.media){
      data.append('media', this.media);
    }

    this.postService.publish(data).subscribe({
      next: (post) => {
        this.postCreated.emit(post);
        this.description.set('');
        this.message.set('');
        this.onRemoveFile();
      },

      error: (err : HttpErrorResponse) => {
        if(err.status === HttpStatusCode.Unauthorized){
          this.router.navigate(["/login"]);
        }
      }
    })
  }

  ngOnDestroy() {
    this.revokPreview();
  }
}
