import { Routes } from '@angular/router';

export const routes: Routes = [
    {
        path: '',
        loadComponent: () =>
            import('./login/login').then(m => m.Login)
    },
    {
        path: 'register',
        loadComponent: () =>
            import('./register/register').then(m => m.Register)
    },
    {
        path: 'profile',
        loadComponent: () =>
            import('./profile/profile').then(m => m.Profile)
    }
];
