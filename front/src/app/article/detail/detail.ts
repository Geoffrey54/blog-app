import { Component, computed, input } from '@angular/core';
import { Article } from '../../models/article.model';
import { articles } from '../article.data';

@Component({
  imports: [],
  selector: 'app-detail',
  styleUrl: './detail.css',
  templateUrl: './detail.html',
})
export class Detail {
  slug = input.required<string>();
  private article: Article | undefined;
  private articles: Article[] = articles;

  ngOnInit() {
    const articleNum = this.slug();
    this.article = this.articles.find((a) => a.slug === articleNum && a.publie);
  }
}
