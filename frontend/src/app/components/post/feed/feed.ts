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

  syncPost(changed: Post) {
    this.posts.update(all => all.map(p => p.id === changed.id ? changed : p));
  }

  replacePost(updated: Post) {
    this.posts.update(
      allPosts => allPosts.map(
        p => p.id === updated.id ?
         {...updated,
          liked : p.liked,
          reactionsCount: p.reactionsCount,
          commentsCount : p.commentsCount,
        }
          : p
    ));
  }

  removePost(removed: Post){
    this.posts.update(allPosts => allPosts.filter((p) => p.id !== removed.id));
  }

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
        this.hasMore.set(newPosts.length == 10);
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
