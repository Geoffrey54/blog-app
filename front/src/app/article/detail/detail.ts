import { Component, computed, inject, input, signal } from '@angular/core';
import { ArticleModel } from '../../models/article.model';
import { articles } from '../article.data';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs';
import { ArticleService } from '../../service/article-service';

@Component({
  imports: [],
  selector: 'app-detail',
  styleUrl: './detail.css',
  templateUrl: './detail.html',
})
export class Detail {
  slug = input.required<string>();
  private article: ArticleModel | undefined;
  private articles: ArticleModel[] = articles;

  ngOnInit() {
    const articleNum = this.slug();
    this.article = this.articles.find((a) => a.slug === articleNum && a.publie);
  }
}
