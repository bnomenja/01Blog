import { Component, inject, input, model, output, signal } from '@angular/core';
import { Post, PostService } from '../../../service/post';
import { DatePipe } from '@angular/common';
import { MatIcon } from '@angular/material/icon';
import { ReactionService } from '../../../service/reaction';
import { Feed } from '../../comments/feed/feed';
import { CommentService } from '../../../service/comments';
import { AuthService } from '../../../service/auth';
import { Create } from '../create/create';

@Component({
  imports: [DatePipe, MatIcon, Feed, Create],
  selector: 'app-post-card',
  styleUrl: './post-card.css',
  templateUrl: './post-card.html',
})
export class PostCard {
  post = model.required<Post>();
  currentUser = inject(AuthService).currentUser;

  postService = inject(PostService);
  reactionService = inject(ReactionService);
  commentService = inject(CommentService);

  showComments = signal(false);
  modifyPost = signal(false);

  editing = signal(false);
  postUpdated = output<Post>();
  postRemoved = output<Post>();

  onUpdated(post: Post): void {
    this.editing.set(false);
    this.postUpdated.emit(post);
  }

  removePost(){
    this.postService.delete(this.post().id).subscribe({
      next : () => this.postRemoved.emit(this.post()),
      error : (err) => console.error(err),
    })
  }

  toogleComments(){
    this.showComments.update((showComs) => !showComs);
    this.refreshCount();
  }

  refreshCount() {
    this.commentService.getCommentsCount(this.post().id).subscribe({
      next: (count) => this.post.update(p => ({
      ...p,
      commentsCount : count
    })),
      error: (err) => console.error(err),
    });
  }

  react(){
    const req = this.post().liked ? 
      this.reactionService.removeReaction(this.post().id) :
      this.reactionService.addReaction(this.post().id);

    req.subscribe({
      next : () => this.post.update((p) => ({
        ...p,
        liked : !p.liked,
        reactionsCount: p.reactionsCount + (p.liked ? -1 : 1)
      }))
    });
  }
}
