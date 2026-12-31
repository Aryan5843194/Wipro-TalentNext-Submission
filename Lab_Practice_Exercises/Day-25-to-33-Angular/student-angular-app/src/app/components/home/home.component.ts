// Day 26 - Data binding: interpolation, property, event, two-way (ngModel)
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css',
})
export class HomeComponent {
  title = 'Welcome to Student App';
  studentName = 'Aryan Singh';
  rollNumber = 2300030048;
  isButtonDisabled = false;
  clickCount = 0;
  userName = '';

  onButtonClick(): void {
    this.clickCount++;
    console.log('Button clicked', this.clickCount, 'times');
  }

  toggleButton(): void {
    this.isButtonDisabled = !this.isButtonDisabled;
  }
}
