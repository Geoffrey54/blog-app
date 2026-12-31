import { Component, signal } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { Connexion } from './connexion/connexion';

@Component({
  imports: [RouterOutlet, RouterLink, Connexion],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('blog de Geoffrey');
}
