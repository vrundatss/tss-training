import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AprroveBank } from './aprrove-bank';

describe('AprroveBank', () => {
  let component: AprroveBank;
  let fixture: ComponentFixture<AprroveBank>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [AprroveBank]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AprroveBank);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
