import { Directive, ElementRef } from '@angular/core';

@Directive({
  selector: '[appSetbackground]',
  standalone: false
})
export class Setbackground {
  // private element : ElementRef

  constructor(private element : ElementRef) {
    // this.element = element
    this.element.nativeElement.style.backgroundColor = 'gray'
   }

  
}
