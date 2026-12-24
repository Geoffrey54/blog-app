import { Component, computed, inject, input, signal } from '@angular/core';
import { ArticleModel } from '../../models/article.model';
import { articles } from '../article.data';
import { HttpClient } from '@angular/common/http';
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
  // private article = toSignal(this.articleService.getArticle(this.slug()), { initialValue: null });
  private article = toSignal(
    toObservable(this.slug).pipe(
      switchMap((slug) => this.articleService.getArticle(slug)),
      catchError(() => of(null)),
    ),
  );
}
