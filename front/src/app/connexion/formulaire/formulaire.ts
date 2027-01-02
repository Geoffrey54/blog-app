import { Component, inject, signal } from '@angular/core';
import { form, FormField, required } from '@angular/forms/signals';

@Component({
  imports: [FormField],
  selector: 'app-formulaire',
  styleUrl: './formulaire.css',
  templateUrl: './formulaire.html',
})
export class Formulaire {
  /*connexion: FormGroup = new FormGroup({
    login: new FormControl('', Validators.required),
    password: new FormControl('', Validators.required),
  });*/

  loginForm = signal({
    login: '',
    password: '',
  });

  connexion = form(this.loginForm, (champs) => {
    required(champs.login);
    required(champs.password);
  });

  onSubmit() {}
}
