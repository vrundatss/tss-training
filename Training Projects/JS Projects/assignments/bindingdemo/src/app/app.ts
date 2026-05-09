import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {
  companyName = "TSS Consuatancy" 
  name = "Vrunda Chavda"

  img = "/mermaid-diagram.png"
  width = "300"
  // protected readonly title = signal('bindingdemo');

  hidden = true

  str=""
  changeData(event : any){
    // console.log("value is : " + event.target.value);
    this.str = event.target.value
  }

  textColor ="blue"



  products=[

  {id:1,name:"Watch",color:"Black",price:250,available:"Available",image:"/assets/watch.png"},

  {id:2,name:"Mobile",color:"Blue",price:500,available:"Available",image:"/assets/mobile.png"},

  {id:3,name:"Refrigerator",color:"Gray",price:3000,available:"Not Available",image:"/assets/frige.jfif"},

  {id:4,name:"Television",color:"White",price:4000,available:"Available",image:"/assets/tv.jfif"},

]
 
 
}
