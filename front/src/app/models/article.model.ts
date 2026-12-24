export interface ArticleModel {
  id: number;
  titre: string;
  slug: string;
  contenu: string;
  date_creation: string;
  date_maj?: string;
  publie: boolean;
}
