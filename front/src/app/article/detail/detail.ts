import { Component, computed, inject, input, signal } from '@angular/core';
import { ArticleModel } from '../../models/article.model';
import { HttpClient, HttpErrorResponse, HttpResponse } from '@angular/common/http';
import { catchError, of, switchMap, tap } from 'rxjs';
import { ArticleService } from '../../service/article-service';
import { toObservable, toSignal } from '@angular/core/rxjs-interop';
import { DatePipe } from '@angular/common';

@Component({
  imports: [DatePipe],
  selector: 'app-detail',
  styleUrl: './detail.css',
  templateUrl: './detail.html',
})
export class Detail {
  private articleService = inject(ArticleService);
  slug = input.required<string>();
  error = signal<number>(0);
  // private article = toSignal(this.articleService.getArticle(this.slug()), { initialValue: null });
  private article = toSignal(
    toObservable(this.slug).pipe(
      switchMap((slug) => {
        const response = this.articleService.getArticle(slug).pipe(
          catchError((error: HttpErrorResponse) => {
            if (error.status) {
              this.error.set(error.status);
              return of(null);
            } else {
              return of(null);
            }
          }),
        );
        this.error.set(0);
        return response;
      }),
    ),
    { initialValue: null },
  );
}
