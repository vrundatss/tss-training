import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class CourseService {
  

  private url : string  = "https://localhost:8080/customer/approveCustomer" 

  
  doRegister(data : string){
    console.log(data);     //Observable (get , put , post , delete)
    
  }
}
