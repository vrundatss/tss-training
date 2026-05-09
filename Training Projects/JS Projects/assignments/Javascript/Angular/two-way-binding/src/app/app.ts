import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {

  data = 'ABC'
  twoWayFunction(){
    console.log(this.data);
    
  }

  // isTrue = 'yes'

  players = [1 , 2, 3, 4, 5]

  playerName = ''
  
  receiveData(data:string){
    console.log(data);
    
  }

  name = 'Vrunda Chavda';
  
}
