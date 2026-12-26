import { Component, inject, signal } from '@angular/core';
import { AsyncPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ArticleService } from '../service/article-service';
import { ArticleModel } from '../models/article.model';
import { catchError, Observable, of, tap } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  imports: [RouterLink],
  selector: 'app-article',
  styleUrl: './article.css',
  templateUrl: './article.html',
})
export class Article {
  private articleService = inject(ArticleService);
  private articles = toSignal(
    this.articleService?.getArticles().pipe(
      catchError(() => {
        return of(null);
      }),
      tap((data) => console.log('data', data)),
    ),
    { initialValue: [] },
  );

  private sliceContenu(contenu: string): string {
    return contenu.substring(0, 150) + '...';
  }
}
