import { inject } from "@angular/core";
import { AuthService } from "./service/auth";
import { CanActivateFn, Router } from "@angular/router";
import { catchError, map, of } from "rxjs";

export const AuthGuard: CanActivateFn = () =>{
    const auth = inject(AuthService);
    const router = inject(Router);

    return auth.getMe().pipe(
        map(() => true),
        catchError(()=> of(router.parseUrl("/login")))
    )
}