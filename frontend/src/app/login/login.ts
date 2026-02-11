import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink, CommonModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  credentials = {
    email: '',
    password: ''
  };

  constructor(private router: Router) { }

  onLogin() {
    console.log('User Logging in:', this.credentials);
    // TODO: Call backend service to login
    // For now, redirect to profile on success
    this.router.navigate(['/profile']);
  }
}
