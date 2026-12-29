import { Routes } from '@angular/router';
import { Register } from './components/register/register';
import { Login } from './components/login/login';
import { AuthGuard } from './auth.guard';
import { Feed } from './components/post/feed/feed';
import { Users } from './components/users/users';
import { Profile } from './components/profile/profile';
import { NotificationFeed } from './components/notification/feed/feed';

export const routes: Routes = [
    {path : "", redirectTo: "/feed", pathMatch: 'full'},
    {path :"register", component : Register},
    {path : "login", component : Login},
    {path: "feed", component: Feed, canActivate: [AuthGuard]},
    {path: "users", component: Users, canActivate: [AuthGuard]},
    {path: "profile/:username", component: Profile, canActivate: [AuthGuard]},
    {path: "notifications", component: NotificationFeed, canActivate: [AuthGuard]},
];
