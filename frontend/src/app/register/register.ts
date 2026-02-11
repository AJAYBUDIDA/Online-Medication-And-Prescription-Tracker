import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink, CommonModule],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {
  user = {
    fullName: '',
    email: '',
    password: '',
    role: ''
  };

  onSubmit() {
    console.log('User Registered:', this.user);
    // TODO: Call backend service to register user
  }
}
