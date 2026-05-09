import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Account } from './account';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class AccountService {
  
   private baseUrl = 'http://localhost:8080/bankingapp/accounts';

  constructor(private http: HttpClient) {}

  addAccount(accountData: Account): Observable<Account> {
    return this.http.post<Account>(`${this.baseUrl}/add`, accountData);
  }

  getAllAccounts(): Observable<any> {
    return this.http.get(`${this.baseUrl}`);
  }
}
