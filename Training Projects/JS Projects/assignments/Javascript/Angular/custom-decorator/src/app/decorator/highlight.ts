import { Directive, ElementRef, Renderer2 } from '@angular/core';

@Directive({
  selector: '[appHighlight]',
  standalone: false
})
export class Highlight {

  constructor(private element : ElementRef , private renderer : Renderer2) { }

  // it is executed after component fully loaded
  // directly target to element using directive => Inject Attack
  // use rendering as wrapper for security

  ngOnInit(){
      this.renderer.setStyle(this.element.nativeElement, "backgroudColor" , 'blue')
      this.renderer.addClass(this.element.nativeElement , "container1")
  }

  
}
