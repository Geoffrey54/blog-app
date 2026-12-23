import { Component, input } from '@angular/core';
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
    console.log('id:' + this.id());
    this.contenu = this.articles[this.id()-1].contenu;
    this.titre = this.articles[this.id()-1].titre;
    this.dateP = this.articles[this.id()-1].date_creation;
  }
}
