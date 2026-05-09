import { Component, ElementRef, ViewChild } from '@angular/core';
import { log } from 'console';

@Component({
  selector: 'app-home',
  standalone: false,
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home {

  sendInputData(data:HTMLInputElement)
  {
    console.log(data.value);
    
  }

  name = 'Xyz'
  @ViewChild('inputVCRef') inputRef !: ElementRef
  sendInputViewChildData(){
    console.log(this.inputRef.nativeElement.value);

    this.name = this.inputRef.nativeElement.value;
    
  }
}
