import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Dashboard } from '../admin/component/dashboard/dashboard';
import { ClientComponent } from './component/client-component/client-component';

const routes: Routes = [
    {path : "" , component:ClientComponent}
  
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ClientRoutingModule { }
