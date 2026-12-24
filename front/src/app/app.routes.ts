import { Routes } from '@angular/router';
import { Detail } from './article/detail/detail';
import { Article } from './article/article';

export const routes: Routes = [
  {
    path: '',
    component: Article,
  },
  {
    path: 'article/:slug',
    component: Detail,
  },
];


