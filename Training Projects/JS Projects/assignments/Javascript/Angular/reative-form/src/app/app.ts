import { Component, signal } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { StudentService } from './student-service';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {

  reativeForm !: FormGroup
  
  genders: string[] = ['Male', 'Female']
  hobbies: string[] = ['Reading', 'Watching Movies', 'Traveling']
  selectedHobbies: string[] = []

  constructor(private fb : FormBuilder , private studentService : StudentService){}

  ngOnInit(){
    // this.reativeForm = new FormGroup({
    //   name : new FormControl(null , Validators.required),
    //   email: new FormControl(null, [Validators.email , Validators.required ]),
    //   mobile : new FormControl(null , [Validators.required , Validators.minLength(10)])
    // })

 this.reativeForm = this.fb.group({
  name: ['', [Validators.required]],
  email: ['', [Validators.email, Validators.required]],
  mobile: ['', [Validators.minLength(10), Validators.required]],
  gender: ['', [Validators.required]],
  country: ['', [Validators.required]],
  selectedHobbies: [[], [Validators.required]]
});

  }

onSubmit() {

  if (this.reativeForm.valid) {
    this.studentService.registerStudent(this.reativeForm.value);

    // reset AFTER submission
    this.reativeForm.reset();
    this.selectedHobbies = [];
  }

}

 onHobbyChange(event: any) {
  const value = event.target.value;

  if (event.target.checked) {
    this.selectedHobbies.push(value);
  } else {
    this.selectedHobbies = this.selectedHobbies.filter(h => h !== value);
  }

  this.reativeForm.get('selectedHobbies')?.setValue(this.selectedHobbies);
}


}
