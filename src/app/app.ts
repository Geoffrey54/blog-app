import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Article } from './article/article';

@Component({
  imports: [RouterOutlet, Article],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('blog');
}
