import { Component, inject, input, output, signal, OnInit, OnDestroy } from '@angular/core';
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
export class Create{
  private postService = inject(PostService);
  private router = inject(Router);

  description = signal('');
  media : File | null = null;
  message = signal('');

  post = input<Post>();
  removeMedia = false;

  postCreated = output<Post>();
  postUpdated = output<Post>();
  canceled = output<void>();
  
  preview = signal<string|null>(null);
  isvideo = signal(false)

  ngOnInit() {
    const post = this.post();
    if (!post) return;

    this.description.set(post.description);
    if (post.mediaUrl) {
      this.preview.set('uploads/' + post.mediaUrl);
      this.isvideo.set(post.mediaKind === 'VIDEO');
    }
  }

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
    this.removeMedia = false;
    this.isvideo.set(file.type.startsWith('video/'));
    this.preview.set(URL.createObjectURL(file));
  }

  onRemoveFile() {
    this.revokPreview();
    this.preview.set(null);
    this.isvideo.set(false);
    this.media = null;
    this.removeMedia = true;
  }

  revokPreview(){
    const old = this.preview();
    if(old) URL.revokeObjectURL(old);
  }

  onSubmit(){
    const trimedDescprition = this.description().trim();
    if (trimedDescprition.length < 3 || trimedDescprition.length >500){
      this.message.set('descrpition is mandatory');
      return;
    }

    const data = new FormData;
    data.append('description', trimedDescprition);
    
    if (this.media){
      data.append('media', this.media);
    }

    const current = this.post();
    if (current && this.removeMedia) {
      data.append('removeMedia', 'true');
    }

    const request = current
      ? this.postService.update(current.id, data)
      : this.postService.publish(data);

    request.subscribe({
      next: (post) => {
        if (current) {
          this.postUpdated.emit(post);
          return;
        }
        this.postCreated.emit(post);
        this.description.set('');
        this.message.set('');
        this.onRemoveFile();
      },

      error: (err : HttpErrorResponse) => {
        if(err.status === HttpStatusCode.Unauthorized){
          this.router.navigate(["/login"]);
          return;
        }
        this.message.set('Something went wrong. Please try again.');
      }
    })
  }

  ngOnDestroy() {
    this.revokPreview();
  }
}