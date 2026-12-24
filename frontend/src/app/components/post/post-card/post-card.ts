import { Component, inject, input, model } from '@angular/core';
import { Post } from '../../../service/post';
import { DatePipe } from '@angular/common';
import { MatIcon } from '@angular/material/icon';
import { ReactionService } from '../../../service/reaction';

@Component({
  imports: [DatePipe, MatIcon],
  selector: 'app-post-card',
  styleUrl: './post-card.css',
  templateUrl: './post-card.html',
})
export class PostCard {
  post = model.required<Post>();
  reactionService = inject(ReactionService);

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
