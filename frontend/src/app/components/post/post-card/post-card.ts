import { Component, inject, input, model, signal } from '@angular/core';
import { Post } from '../../../service/post';
import { DatePipe } from '@angular/common';
import { MatIcon } from '@angular/material/icon';
import { ReactionService } from '../../../service/reaction';
import { Feed } from '../../comments/feed/feed';

@Component({
  imports: [DatePipe, MatIcon, Feed],
  selector: 'app-post-card',
  styleUrl: './post-card.css',
  templateUrl: './post-card.html',
})
export class PostCard {
  post = model.required<Post>();
  reactionService = inject(ReactionService);
  showComments = signal(false);

  updateCommentCount(count :number){
    this.post.update(p => ({
      ...p,
      commentsCount : count
    }))
  }

  toogleComments(){
    this.showComments.update((showComs) => !showComs);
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
