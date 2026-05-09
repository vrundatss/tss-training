import { CommonModule } from '@angular/common';
import { Component, Output, EventEmitter, Input } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-child',
  standalone: true,  
  imports: [CommonModule , FormsModule], 
  templateUrl: './child.html',
  styleUrls: ['./child.css']
})
export class Child {

  playerName = '';

  @Output()
  // sendNameEvent: EventEmitter<string> = new EventEmitter<string>();
  sendNameEvent = new EventEmitter<string>();

  sendData() {
       this.sendNameEvent.emit(this.playerName);
  }

  @Input() name : string = ''


}