import { Component, input } from '@angular/core';
import { Comment } from '../../../service/comments';
import { DatePipe } from '@angular/common';

@Component({
  imports: [DatePipe],
  selector: 'app-comment-card',
  styleUrl: './comment-card.css',
  templateUrl: './comment-card.html',
})
export class CommentCard {
  comment = input.required<Comment>();
}
