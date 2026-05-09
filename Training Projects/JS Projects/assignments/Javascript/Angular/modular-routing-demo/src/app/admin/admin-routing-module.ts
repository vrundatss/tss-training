import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Dashboard } from './component/dashboard/dashboard';
import { AprroveBank } from './component/aprrove-bank/aprrove-bank';
import { AprroveClient } from './component/aprrove-client/aprrove-client';
import { BankList } from './component/bank-list/bank-list';
import { ClientList } from './component/client-list/client-list';

const routes: Routes = [
  {
    path: "", component: Dashboard,
    children: [
      { path: "admin-approve-bank", component: AprroveBank },
      { path: "admin-approve-client", component: AprroveClient },
      { path: "admin-bank-list", component: BankList },
      { path: "admin-client-list", component: ClientList }
    ]
  },



];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class AdminRoutingModule { }
