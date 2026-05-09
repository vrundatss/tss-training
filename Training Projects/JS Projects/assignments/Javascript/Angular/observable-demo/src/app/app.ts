import { Component, signal } from '@angular/core';
import { Observable, of } from 'rxjs';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {

  // 1. Uisng observable constructor

  myObservable = new Observable((val) => {
    val.next("1")
    val.next("2")
    val.next("3")
    val.error(new Error("Error during submission"))
    val.complete()
  })

  // 2. Using Create Method

  // myObervable = Observable.create((val:any) =>{
  //   val.next("1")
  //   val.next("2")
  //   val.error("Eror...")
  //   val.complete()
  // })

  // 3. Using of() operator

  // array = [1 ,2, 3]
  // myObervable = of(23 , 1 ,"Hello" , this.array)


  // 4. Using from operator
  // array = [1 ,2, 3]
  // myObervable = from(23 , 1 ,"Hello" , this.array)



  // Observer with event handler
  ngOnInit(){
    this.myObservable.subscribe((data) =>{
      console.log(data);
      
    },
    (err) =>{
        console.log(err.message());
        
    },
    ()=>{
      console.log("Complete Data submission...");
      
    }
  )
  }

}
