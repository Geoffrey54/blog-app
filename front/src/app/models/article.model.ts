export interface ArticleModel {
  id: number;
  titre: string;
  slug: string;
  contenu: string;
  dateCreation: string;
  dateMaj?: string;
  publie: boolean;
}
