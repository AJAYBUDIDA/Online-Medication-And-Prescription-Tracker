import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css',
})
export class Profile {
  user = {
    fullName: '',
    email: '',
    password: '',
    role: '',
    medicalLicense: '',
    specialization: '',
    medicalHistory: '',
    pharmacyName: '',
    shopAddress: ''
  };

  onUpdate() {
    console.log('Profile Updated:', this.user);
    // TODO: Call backend service to update profile
  }
}
