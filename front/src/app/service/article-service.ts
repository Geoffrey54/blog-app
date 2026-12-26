import { inject, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { ArticleModel } from '../models/article.model';
import { Observable, tap } from 'rxjs';
import { API_URL } from '../api-url';


@Service()
export class ArticleService {
  private httpClient = inject(HttpClient);

  public getArticles(): Observable<ArticleModel[]> {
    return this.httpClient
      .get<ArticleModel[]>(API_URL + `/articles`, {})
      .pipe(tap((test) => console.log("articles",test)));
  }

  public getArticle(slug: string): Observable<ArticleModel> {
    return this.httpClient.get<ArticleModel>(API_URL + `/article/` + slug, {});
  }
}
