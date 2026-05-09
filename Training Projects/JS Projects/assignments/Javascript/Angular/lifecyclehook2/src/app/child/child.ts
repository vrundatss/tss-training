import { Component, ElementRef, ViewChild } from '@angular/core';

@Component({
  selector: 'app-child',
  standalone: false,
  templateUrl: './child.html',
  styleUrl: './child.css',
})
export class Child {

  data = ''

  @ViewChild('pref') para !: ElementRef
  ngAfterContentInit() {
    console.log("Child ng After Content Init....");

  }

  ngAfterContentChecked() {
    console.log("Child ng After Content Checked....");

  }

  ngAfterViewInit() {
    console.log("Child ng After View Init...");

  }

  ngAfterViewChecked() {
    console.log("Child ng After View Checked...");

  }
  ngOnChanges() {
    console.log("Inside ng on Changes....");
  }
  ngDoCheck() {
    console.log("ngDoCheck()...");

  }
  
  ngOnDestroy() {
    console.log("Child ngOnDestroy called...");
  }

}
