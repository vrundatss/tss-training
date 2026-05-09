import { Component } from '@angular/core';

@Component({
  selector: 'app-todo',
  standalone: false,
  templateUrl: './todo.html',
  styleUrl: './todo.css',
})
export class Todo {

  
  // todos: any[] = [];

  // addTodo(title: string) {
  //   this.todos.push({
  //     id: Date.now(),
  //     title: title,
  //     completed: false
  //   });
  // }

  // deleteTodo(id: number) {
  //   this.todos = this.todos.filter(t => t.id !== id);
  // }

  // toggleStatus(id: number) {
  //   this.todos = this.todos.map(t =>
  //     t.id === id ? { ...t, completed: !t.completed } : t
  //   );
  // }

  // get pendingTodos() {
  //   return this.todos.filter(t => !t.completed);
  // }

  // get completedTodos() {
  //   return this.todos.filter(t => t.completed);
  // }
  
   todos: any[] = [];

  addTodo(todo: string) {
    this.todos.push({
      id: Date.now(),
      title: todo,
      completed: false
    });
  }

  deleteTodo(id: number) {
    this.todos = this.todos.filter(t => t.id !== id);
  }
}
