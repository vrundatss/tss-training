import { Component, signal } from '@angular/core';
// import { RouterOutlet } from '@angular/router';
import { filter } from 'rxjs';
import { Filter } from './filter/filter';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone : true,
  imports: [CommonModule , Filter],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

    courses = [
    {
      id: 101,
      name: 'Python',
      author: 'Yogesh',
      duration: 48,
      price: 0.0,
      type: 'Free',

      rating: 4.5,
      image: 'python.jpg',
      description: 'In this course you will learn basic of python',
    },

    {
      id: 102,
      name: 'Java',
      author: 'Bharat',
      duration: 45,
      price: 250.0,
      type: 'Paid',

      rating: 4.5,
      image: 'java.jpg',
      description: 'In this course you will learn basic of core java',
    },

    {
      id: 103,
      name: 'Angular',
      author: 'Rishi',
      duration: 50,
      price: 500.0,
      type: 'Paid',

      rating: 4.5,
      image: 'angular.jpg',
      description: 'In this course you will learn basic of angular',
    },

    {
      id: 104,
      name: 'React',
      author: 'Mahesh',
      duration: 30,
      price: 0.0,
      type: 'Free',

      rating: 4.5,
      image: 'react.jpg',
      description: 'In this course you will learn basic of react',
    },

    {
      id: 105,
      name: 'DotNet',
      author: 'Ram',
      duration: 40,
      price: 40.0,
      type: 'Paid',

      rating: 4.5,
      image: 'dotnet.jpg',
      description: 'In this course you will learn basic of dotnet C#',
    },
  ];


  filteredCourses = [...this.courses];


  //   onSearchTermChange(searchTerm: string) {
  //   this.filteredCourses = this.courses.filter(course =>
  //     course.name.toLowerCase().includes(searchTerm.toLowerCase())
  //   );
  //   console.log('Search term changed:', searchTerm);  
  // }
  

  onFilterChange(filterValue: string){
    if(filterValue === 'All')
    {
      this.filteredCourses = [...this.courses];   
      return;   
    }

    this.filteredCourses =this.courses.filter(c => c.type == filterValue)
    console.log(filterValue);
    console.log(this.filteredCourses);
    
  }

  getAllCourses(){
      return this.courses.length
  }
    
  getPaidCourses(){
    this.courses.filter(c => c.type == 'Paid').length
  }
  getFreeCourses(){
    this.courses.filter(c => c.type == 'Free').length
  }
}
