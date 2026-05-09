import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class StudentService {
  
    constructor() {}

  registerStudent(studentData: any) {
    console.log("Student Registered...");
    console.log(studentData);
  }


}
