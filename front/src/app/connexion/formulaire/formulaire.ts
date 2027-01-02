import { Component, inject, signal } from '@angular/core';
import { form, FormField, FormRoot, required } from '@angular/forms/signals';
import { FormsModule } from '@angular/forms';
import { AuthenticateService } from '../../service/authenticate-service';
import { firstValueFrom } from 'rxjs';
import { HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';

@Component({
  imports: [FormField, FormRoot, FormsModule],
  selector: 'app-formulaire',
  styleUrl: './formulaire.css',
  templateUrl: './formulaire.html',
})
export class Formulaire {
  protected readonly authenticateService = inject(AuthenticateService);
  private router = inject(Router);
  /*connexion: FormGroup = new FormGroup({
    login: new FormControl('', Validators.required),
    password: new FormControl('', Validators.required),
  });*/
  protected error = signal<number | null>(null);

  loginForm = signal({
    login: '',
    password: '',
  });

  connexion = form(this.loginForm, (champs) => {
    required(champs.login);
    required(champs.password);
  });

  async onSubmit() {
    try {
      this.authenticateService.token.set(
        await firstValueFrom(
          this.authenticateService.login(this.loginForm().login, this.loginForm().password),
        ),
      );
      this.error.set(null);
      this.router.navigate(['create']);
    } catch (error) {
      if (error instanceof HttpErrorResponse) {
        this.error.set(error.status);
      }
    }
  }
}
