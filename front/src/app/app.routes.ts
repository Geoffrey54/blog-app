import { Routes } from '@angular/router';
import { Detail } from './article/detail/detail';
import { Article } from './article/article';
import { PageNotFound } from './page-not-found/page-not-found';
import { Formulaire } from './connexion/formulaire/formulaire';
import { Creation } from './article/creation/creation';

export const routes: Routes = [
  {
    path: '',
    component: Article,
  },
  {
    path: 'connexion',
    component: Formulaire,
  },
  {
    path: 'article/:slug',
    component: Detail,
  },
  {
    path: 'create',
    component: Creation,
  },
  { path: '**', component: PageNotFound },
];


