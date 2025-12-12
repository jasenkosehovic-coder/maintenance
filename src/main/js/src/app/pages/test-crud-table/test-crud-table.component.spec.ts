import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TestCrudTableComponent } from './test-crud-table.component';

describe('TestCrudTableComponent', () => {
  let component: TestCrudTableComponent;
  let fixture: ComponentFixture<TestCrudTableComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TestCrudTableComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TestCrudTableComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
