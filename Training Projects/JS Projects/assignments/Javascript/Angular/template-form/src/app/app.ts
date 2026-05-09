import { Component, ElementRef, getNgModuleById, signal } from '@angular/core';
import { NgForm } from '@angular/forms';
import { Student } from './student';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {

  name: string = ""
  email: string = ""
  mo: string = ""
  country: string = ""
  genders: string[] = ['Male', 'Female']
  gen: string = ""
  hobbies: string[] = ['Reading', 'Watching Movies', 'Traveling']
  selectedHobbies: string[] = []


  students: Student[] = [];

  sendData(data: NgForm) {

    const newStudent : Student ={
      id: new Date().getTime(),
      name: data.value.name,
      email: data.value.email,
      mobile: data.value.mobile,
      country:data.value.country,
      gender: data.value.gender,
      hobbies: [...this.selectedHobbies]
    }

    this.students.push(newStudent);

    console.log(this.students);
    

    data.reset();                 
    this.selectedHobbies = [];  

    // console.log(data.value);

    // this.name = data.value.name;
    // this.email = data.value.email;
    // this.mo = data.value.mobile;
    // this.country = data.value.country
    // this.gen = data.value.gender

    // console.log(this.name);
    // console.log(this.email);
    // console.log(this.mo);
    // console.log(this.country);
    // console.log(this.gen);
    // console.log(this.selectedHobbies);

  }

  onHobbyChange(event: any) {
    const value = event.target.value;

    if (event.target.checked) {
      this.selectedHobbies.push(value);
    } else {
      this.selectedHobbies = this.selectedHobbies.filter(h => h !== value);
    }
  }
}
