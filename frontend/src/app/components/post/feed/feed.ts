import { Component, inject, signal } from '@angular/core';
import { Post, PostService } from '../../../service/post';
import { HttpErrorResponse, HttpStatusCode } from '@angular/common/http';
import { Router } from '@angular/router';
import { PostCard } from '../post-card/post-card';
import { AuthService } from '../../../service/auth';
import { Navbar } from '../../navbar/navbar';
import { Create } from '../create/create';

@Component({
  imports: [Navbar, PostCard, Create],
  selector: 'app-feed',
  styleUrl: './feed.css',
  templateUrl: './feed.html',
})
export class Feed {
  private postService = inject(PostService);
  private router = inject(Router);
  private auth = inject(AuthService);

  currentUser = this.auth.currentUser;
  showCreate = signal(false);
  hasMore = signal(true);


  posts = signal<Post[]>([]);

  addPost(post: Post){
    this.posts.update((allPosts)=> [post, ...allPosts]);
    this.showCreate.set(false);
  }

  loadPost(){
    if (!this.hasMore()) return;

    const last = this.posts().at(-1);

    this.postService.getPost(last).subscribe({
      next: (newPosts) => {
        this.posts.update(allPosts => [...allPosts, ...newPosts]);  
        if(newPosts.length < 10) this.hasMore.set(false);
      },

      error: (err : HttpErrorResponse) => {
        if(err.status === HttpStatusCode.Unauthorized){
          this.router.navigate(["/login"]);
        }
      }
    })
  }

  reload(){
    this.posts.set([]);
    this.hasMore.set(true);
    this.loadPost();
  }


  ngOnInit(){
    this.loadPost();
  }
}
