import { Component } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-formulaire',
  styleUrl: './formulaire.css',
  templateUrl: './formulaire.html',
})
export class Formulaire {
  connexion: FormGroup = new FormGroup({
    login: new FormControl('', Validators.required),
    password: new FormControl('', Validators.required),
  });

  onSubmit() {
    const formData = this.connexion.value;
    console.log(formData.login, formData.password);
  }
}
