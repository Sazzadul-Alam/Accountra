import { TestBed } from '@angular/core/testing';

import { ProductTargetService } from './product-target.service';

describe('ProductTargetService', () => {
  let service: ProductTargetService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ProductTargetService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
