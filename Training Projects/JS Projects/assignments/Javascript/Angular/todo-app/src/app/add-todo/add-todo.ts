import { Component, EventEmitter, Output } from '@angular/core';

@Component({
  selector: 'app-add-todo',
  standalone: false,
  templateUrl: './add-todo.html',
  styleUrl: './add-todo.css',
})
export class AddTodo {
   newTodo: string = '';

  @Output() todoAdded = new EventEmitter<string>();

  add() {
    if (this.newTodo.trim()) {
      this.todoAdded.emit(this.newTodo);
      this.newTodo = '';
    }
  }
}
