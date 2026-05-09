import { Component, Output, EventEmitter } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-search',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './search.html',
  styleUrl: './search.css',
})
export class Search {

  enterSearchText = '';

  @Output()
  searchTextChanged: EventEmitter<string> = new EventEmitter<string>();

  getInputText() {
    console.log(this.enterSearchText);
    this.searchTextChanged.emit(this.enterSearchText);
  }
}