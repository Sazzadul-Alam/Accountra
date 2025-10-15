import { TestBed } from '@angular/core/testing';

import { DebitTransactionsService } from './debit-transactions.service';

describe('DebitTransactionsService', () => {
  let service: DebitTransactionsService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DebitTransactionsService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
