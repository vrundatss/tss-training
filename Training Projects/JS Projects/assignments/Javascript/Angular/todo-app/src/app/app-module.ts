import { NgModule, provideBrowserGlobalErrorListeners, provideZonelessChangeDetection } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { Todo } from './todo/todo';
import { AddTodo } from './add-todo/add-todo';
import { TodoList } from './todo-list/todo-list';
import { FormsModule } from '@angular/forms';

@NgModule({
  declarations: [
    App,
    Todo,
    AddTodo,
    TodoList
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideZonelessChangeDetection()
  ],
  bootstrap: [App]
})
export class AppModule { }
