export interface ArticleModel {
  id: number;
  titre: string;
  slug: string;
  contenu: string;
  date_creation: Date;
  date_maj?: Date;
  publie: boolean;
}
