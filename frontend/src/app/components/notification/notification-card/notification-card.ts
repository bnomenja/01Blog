import { DatePipe } from '@angular/common';
import { Component, input, output } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';
import { RouterLink } from '@angular/router';
import { Notification } from '../../../service/notification';

@Component({
  imports: [DatePipe, MatIconModule, RouterLink],
  selector: 'app-notification-card',
  styleUrl: './notification-card.css',
  templateUrl: './notification-card.html',
})
export class NotificationCard {
  notification = input.required<Notification>();
  toggled = output<Notification>();
}