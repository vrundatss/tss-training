import { Directive, ElementRef, HostBinding, HostListener, Input, Renderer2 } from '@angular/core';

@Directive({
  selector: '[appHostlistenerbinding]',
  standalone: false
})
export class Hostlistenerbinding {

  constructor(private element: ElementRef, private renderer: Renderer2) {
  }

  // @HostListener('mouseenter') onMouseEnter(){
  //   this.renderer.setStyle(this.element.nativeElement , 'backgroundColor' , 'blue')
  //   this.renderer.setStyle(this.element.nativeElement , 'transition' , '0.5s')

  //   this.renderer.setStyle(this.element.nativeElement , 'margin' , '10px 10px')
  // }

  //  @HostListener('mouseleave') onMouseLeave(){
  //   this.renderer.setStyle(this.element.nativeElement , 'backgroundColor' , 'transparent')
  //   this.renderer.setStyle(this.element.nativeElement , 'transition' , '0.5s')
  //   this.renderer.setStyle(this.element.nativeElement , 'margin' , '0px 0px')
  // }

  //  @HostListener('mouseenter') onMouseEnter(){
  //   this.renderer.addClass(this.element.nativeElement , 'hovered')
  // }

  //   @HostListener('mouseleave') onMouseLeave(){
  //   this.renderer.removeClass(this.element.nativeElement , 'hovered')
  // }

  @Input() defaultColor?:any
  @HostBinding('style.backgroundColor') background = this.defaultColor
  @HostBinding('style.border') border = 'none'

  @HostListener('mouseenter') onMouseEnter() {
    this.background = 'orange'
    this.border = 'solid 2px'
  }

  @HostListener('mouseleave') onMouseLeave() {
    this.background = 'violet'
    this.border = 'none'
  }

//   @HostBinding('style.backgroundColor') background = 'violet'
//   @HostBinding('style.border') border = 'none'

//  @HostListener('mouseenter')
//   onMouseEnter() {
//     this.renderer.addClass(this.element.nativeElement, 'hovered');
//   }

//   @HostListener('mouseleave')
//   onMouseLeave() {
//     this.renderer.removeClass(this.element.nativeElement, 'hovered');
//   }

}
