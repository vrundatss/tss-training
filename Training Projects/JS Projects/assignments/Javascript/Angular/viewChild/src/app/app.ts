import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Home } from './home/home';
import { Search } from './search/search';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Home, Search],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

  courses = [
    { id: 101, name: "Python", author: "Yogesh", duration: 48, price: 0.00, type: 'Free', rating: 4.5, image: '/python.jfif', description: "In this course you will learn basic of python" },
    { id: 102, name: "Java", author: "Bharat", duration: 45, price: 250.00, type: 'Paid', rating: 4.5, image: '/java.png', description: "In this course you will learn basic of core java" },
    { id: 103, name: "Angular", author: "Rishi", duration: 50, price: 500.00, type: 'Paid', rating: 4.5, image: '/angular.png', description: "In this course you will learn basic of angular" },
    { id: 104, name: "React", author: "Mahesh", duration: 30, price: 0.00, type: 'Free', rating: 4.5, image: '/react.jfif', description: "In this course you will learn basic of react" },
    { id: 105, name: "DotNet", author: "Ram", duration: 40, price: 40.00, type: 'Paid', rating: 4.5, image: '/dotnet.png', description: "In this course you will learn basic of dotnet C#" }
  ];

  filteredCourses = [...this.courses];

  getSearchText(data: string) {
    console.log("inside parent");
    this.filteredCourses = this.courses.filter(course =>
      course.name.toLowerCase().includes(data.toLowerCase())
    );
  }
}

  // getInputData(inputData:HTMLInputElement){
  //   console.log(inputData.value);
  // }

  // @ViewChild('inputSecondRef') secondRef!:ElementRef

  // getSecondInputData(){
  //   console.log(this.secondRef.nativeElement.value);
  // }


  // @ViewChild('inputSendDOB') sendDOB!: ElementRef;
  // @ViewChild('inputDisplay') displayAge!: ElementRef;

  // ageCalculation() {
  //   const dobValue = this.sendDOB.nativeElement.value;

  //   // if (!dobValue) {
  //   //   this.displayAge.nativeElement.value = '';
  //   //   return;
  //   // }

  //   const dob = new Date(dobValue);

  //   // if (isNaN(dob.getTime())) {
  //   //   console.log('Invalid date');
  //   //   return;
  //   // }

  //   const today = new Date();

  //   let age = today.getFullYear() - dob.getFullYear();

  //   const monthDiff = today.getMonth() - dob.getMonth();
  //   if (
  //     monthDiff < 0 ||
  //     (monthDiff === 0 && today.getDate() < dob.getDate())
  //   ) {
  //     age--;
  //   }

  //   this.displayAge.nativeElement.value = age;
  // }
// }
