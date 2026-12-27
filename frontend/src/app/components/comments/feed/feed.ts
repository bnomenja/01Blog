import { Component, inject, input, output, signal } from '@angular/core';
import { Comment, CommentService } from '../../../service/comments';
import { CommentCard } from '../comment-card/comment-card';
import { AuthService } from '../../../service/auth';
import { MatIcon } from '@angular/material/icon';
import { Post } from '../../../service/post';

@Component({
  imports: [CommentCard, MatIcon],
  selector: 'app-feed',
  styleUrl: './feed.css',
  templateUrl: './feed.html',
})
export class Feed {
  userService = inject(AuthService);
  commentService = inject(CommentService);

  currentUser = this.userService.currentUser;

  comments = signal<Comment[]>([]);
  hasMore = signal(true);

  post = input.required<Post>();
  closed = output<void>();

  addComment(field: HTMLInputElement) {
    const content = field.value.trim();
    if (!content) return;

    this.commentService.createComment(this.post().id, content).subscribe({
      next : (newComment) => {
        this.comments.update((allComments => [newComment, ...allComments]));
        field.value = "";
      },
      error : (err) => console.error(err),
    })
  }

  loadComments(){
    const last = this.comments().at(-1);

    this.commentService.getComments(this.post().id, last).subscribe({
      next : (newComments) => {
         this.comments.update((allComments)=> [...allComments, ...newComments]);
         this.hasMore.set(newComments.length == 10);
      },
      error  : (err) => console.error(err)
    });
  }

  ngOnInit(){
    this.loadComments();
  }
}
