import { Component, inject, signal } from '@angular/core';
import { form, FormField, FormRoot, required } from '@angular/forms/signals';
import { FormsModule } from '@angular/forms';
import { AuthenticateService } from '../../service/authenticate-service';
import { firstValueFrom, tap } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';

@Component({
  imports: [FormField, FormRoot, FormsModule],
  selector: 'app-formulaire',
  styleUrl: './formulaire.css',
  templateUrl: './formulaire.html',
})
export class Formulaire {
  protected readonly authenticateService = inject(AuthenticateService);
  protected token = signal<string | undefined>('');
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

  async onSubmit() {
    this.token.set(
      await firstValueFrom(
        this.authenticateService
        .login(this.loginForm().login, this.loginForm().password)
        )
      );
  }
}
