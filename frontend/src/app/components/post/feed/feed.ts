import { Component, inject, signal } from '@angular/core';
import { Post, PostService } from '../../../service/post';
import { HttpErrorResponse, HttpStatusCode } from '@angular/common/http';
import { Router } from '@angular/router';

@Component({
  imports: [],
  selector: 'app-feed',
  styleUrl: './feed.css',
  templateUrl: './feed.html',
})
export class Feed {
  private postService = inject(PostService);
  private router = inject(Router)
  posts = signal<Post[]>([]);

  message = signal('');

  ngOnInit(){
    this.postService.getFirstPosts().subscribe({
      next: (firstPosts) => this.posts.set(firstPosts),
      error: (err : HttpErrorResponse) => {
        if(err.status === HttpStatusCode.Unauthorized){
          this.router.navigate(["/login"]);
        }
      }
    })
  }
}
