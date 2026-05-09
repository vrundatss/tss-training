import { Component, signal } from '@angular/core';
import { Account } from './account';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AccountService } from './account-service';
import { tick } from '@angular/core/testing';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {
reactiveForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private accountService: AccountService
  ) {}

  accounts: Account[] = [];


  ngOnInit(): void {
    this.reactiveForm = this.fb.group({
      holderName: ['', Validators.required],
      balance: ['', [Validators.required]],
      email: ['', [Validators.required, Validators.email]],
      mobileNo: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]]
    });

    this.loadAccounts(); // to load data on page load

  }

  onSubmit(): void {

    if (this.reactiveForm.valid) {

      const accountData: Account = this.reactiveForm.value;

      this.accountService.addAccount(accountData)
        .subscribe({
          next: (response) => {
            console.log('Account Created:', response);

            this.reactiveForm.reset();
            this.loadAccounts();
          },
          error: (error) => {
            console.error('Error:', error);
          }
        });

    } else {
      console.log('Form is invalid');
    }

  }
  
  loadAccounts() {
  this.accountService.getAllAccounts()
    .subscribe({
      next: (response) => {
        console.log("Accounts fetched", response);

        this.accounts = response.content || response;
      },
      error: (error) => {
        console.error("Error fetching accounts...", error);
      }
    });
}

}
