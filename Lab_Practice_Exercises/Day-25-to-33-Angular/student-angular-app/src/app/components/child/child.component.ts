// Day 28 @Input/@Output + Day 29 lifecycle hooks
import {
  AfterViewInit,
  Component,
  DoCheck,
  EventEmitter,
  Input,
  OnChanges,
  OnDestroy,
  OnInit,
  Output,
  SimpleChanges,
} from '@angular/core';

@Component({
  selector: 'app-child',
  standalone: true,
  templateUrl: './child.component.html',
  styleUrl: './child.component.css',
})
export class ChildComponent implements OnChanges, OnInit, DoCheck, AfterViewInit, OnDestroy {
  @Input() message = ''; // data from parent
  @Output() messageEvent = new EventEmitter<string>(); // event to parent

  constructor() {
    console.log('Child: constructor called');
  }

  ngOnChanges(changes: SimpleChanges): void {
    console.log('Child: ngOnChanges called', changes);
  }

  ngOnInit(): void {
    console.log('Child: ngOnInit called');
  }

  ngDoCheck(): void {
    console.log('Child: ngDoCheck called');
  }

  ngAfterViewInit(): void {
    console.log('Child: ngAfterViewInit called');
  }

  ngOnDestroy(): void {
    console.log('Child: ngOnDestroy called');
  }

  sendMessage(): void {
    this.messageEvent.emit('Hello Parent, I am Child Component');
  }
}
