import { Component } from '@angular/core';
import { DataSharedService } from '../../../shared/service/data-shared-service';

@Component({
  selector: 'app-bank-list',
  standalone: false,
  templateUrl: './bank-list.html',
  styleUrl: './bank-list.css',
})
export class BankList {

  bankName = ''
  
  constructor(private dataSharedService : DataSharedService){}

  ngOnInit(){
    // this.bankName = localStorage.getItem('firstName')!

    this.dataSharedService.myName.subscribe(name =>{
      this.bankName = name;
    })

  }
}
