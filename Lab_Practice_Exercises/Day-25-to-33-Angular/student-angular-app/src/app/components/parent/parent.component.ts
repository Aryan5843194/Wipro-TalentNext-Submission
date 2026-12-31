// Day 28 - Parent component: passes @Input, receives @Output event
import { Component } from '@angular/core';
import { ChildComponent } from '../child/child.component';

@Component({
  selector: 'app-parent',
  standalone: true,
  imports: [ChildComponent],
  templateUrl: './parent.component.html',
  styleUrl: './parent.component.css',
})
export class ParentComponent {
  parentMessage = 'Hello Child, I am Parent Component';
  childMessage = '';

  receiveMessage(message: string): void {
    this.childMessage = message;
    console.log('Parent received:', message);
  }

  changeMessage(): void {
    this.parentMessage = 'Parent message changed at ' + new Date().toLocaleTimeString();
  }
}
