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
  id = input.required<number>();
  private contenu: string = '';
  private titre: string = '';
  private dateP: string = '';
  private articles: Article[] = articles;

  ngOnInit() {
    const articleNum =  this.id() - 1;
    this.contenu = this.articles[articleNum].contenu;
    this.titre = this.articles[articleNum].titre;
    this.dateP = this.articles[articleNum].date_creation;
  }
}
