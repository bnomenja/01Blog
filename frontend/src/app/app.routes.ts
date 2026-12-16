import { Routes } from '@angular/router';
import { Register } from './components/register/register';
import { Login } from './components/login/login';
import { Create } from './components/post/create/create';
import { AuthGuard } from './auth.guard';

export const routes: Routes = [
    {path : "", redirectTo: "/feed", pathMatch: 'full'},
    {path :"register", component : Register},
    {path : "login", component : Login},
    {path: "feed", component: Create, canActivate: [AuthGuard]}
];
