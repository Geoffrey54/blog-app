import { Component, inject } from '@angular/core';
import { AsyncPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ArticleService } from '../service/article-service';
import { ArticleModel } from '../models/article.model';
import { Observable } from 'rxjs';

@Component({
  imports: [RouterLink, AsyncPipe],
  selector: 'app-article',
  styleUrl: './article.css',
  templateUrl: './article.html',
})
export class Article {
  private articleService = inject(ArticleService);
  private articles: ArticleModel[] = [];
  private articles$?: Observable<ArticleModel[]>;

  private sliceContenu(contenu: string): string {
    return contenu.substring(0, 150) + '...';
  }

  ngOnInit() {
    this.articles$ = this.articleService?.getArticles();
  }
}
