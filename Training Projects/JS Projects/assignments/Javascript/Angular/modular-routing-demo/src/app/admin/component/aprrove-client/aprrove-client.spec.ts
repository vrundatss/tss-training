import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AprroveClient } from './aprrove-client';

describe('AprroveClient', () => {
  let component: AprroveClient;
  let fixture: ComponentFixture<AprroveClient>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [AprroveClient]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AprroveClient);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
