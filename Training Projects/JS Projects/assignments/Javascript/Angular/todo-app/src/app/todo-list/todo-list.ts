import { Component, EventEmitter, Input, Output } from '@angular/core';

@Component({
  selector: 'app-todo-list',
  standalone: false,
  templateUrl: './todo-list.html',
  styleUrl: './todo-list.css',
})
export class TodoList {
  @Input() todos: any[] = [];

  @Output() delete = new EventEmitter<number>();

  remove(id: number) {
    this.delete.emit(id);
  }
}
