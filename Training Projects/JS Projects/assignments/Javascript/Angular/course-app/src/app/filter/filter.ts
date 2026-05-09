
import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-filter',
  standalone: true,  
  imports: [CommonModule, FormsModule],  
  templateUrl: './filter.html',
  styleUrls: ['./filter.css']
})
export class Filter {

  @Input() all =0
  @Input() free = 0
  @Input() paid = 0

  filterValue: string = '';
  @Output() filterChange = new EventEmitter<string>();
  filterContentChanged() {
    console.log(this.filterValue);
    
    this.filterChange.emit(this.filterValue);
  }
}
