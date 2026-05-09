import { Component, ElementRef, ViewChild } from '@angular/core';
import { BankRegistrationService } from '../../service/bank-registration-service';

import {MatInputModule} from '@angular/material/input';

@Component({
  selector: 'app-bank-dashboard',
  standalone: false,
  templateUrl: './bank-dashboard.html',
  styleUrl: './bank-dashboard.css',
})
export class BankDashboard {
  constructor(private bankService : BankRegistrationService){}
  @ViewChild('inputRef') inputData !: ElementRef
 
  name =''
  sendName(){

    this.name = this.inputData.nativeElement.value
    this.bankService.bankRegistration(this.name)

  }
}
