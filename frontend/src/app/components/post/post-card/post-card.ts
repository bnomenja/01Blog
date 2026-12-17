import { Component, input } from '@angular/core';
import { Post } from '../../../service/post';
import { DatePipe } from '@angular/common';
import { MatIcon } from '@angular/material/icon';

@Component({
  imports: [DatePipe, MatIcon],
  selector: 'app-post-card',
  styleUrl: './post-card.css',
  templateUrl: './post-card.html',
})
export class PostCard {
  post = input.required<Post>();
}
