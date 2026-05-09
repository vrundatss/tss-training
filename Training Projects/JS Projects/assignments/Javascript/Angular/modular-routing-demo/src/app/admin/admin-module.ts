import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { AdminRoutingModule } from './admin-routing-module';
import { Dashboard } from './component/dashboard/dashboard';
import { AprroveBank } from './component/aprrove-bank/aprrove-bank';
import { AprroveClient } from './component/aprrove-client/aprrove-client';
import { ClientList } from './component/client-list/client-list';
import { BankList } from './component/bank-list/bank-list';


@NgModule({
  declarations: [
    Dashboard,
    AprroveBank,
    AprroveClient,
    ClientList,
    BankList
  ],
  imports: [
    CommonModule,
    AdminRoutingModule
  ]
})
export class AdminModule { }
