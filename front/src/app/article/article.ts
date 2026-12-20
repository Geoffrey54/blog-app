import { Component } from '@angular/core';
import { articles } from './article.data';

@Component({
  imports: [],
  selector: 'app-article',
  styleUrl: './article.css',
  templateUrl: './article.html',
})
export class Article {
  private articles = articles;
}
