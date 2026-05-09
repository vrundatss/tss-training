import { TestBed } from '@angular/core/testing';

import { BankRegistrationService } from './bank-registration-service';

describe('BankRegistrationService', () => {
  let service: BankRegistrationService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(BankRegistrationService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
