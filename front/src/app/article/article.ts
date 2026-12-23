import { Component } from '@angular/core';
import { articles } from './article.data';
import { RouterLink } from '@angular/router';

@Component({
  imports: [RouterLink],
  selector: 'app-article',
  styleUrl: './article.css',
  templateUrl: './article.html',
})
export class Article {
  private articles = articles;

  private sliceContenu(contenu: string): string {
    return contenu.substring(0, 150) + '...';
  }
}
