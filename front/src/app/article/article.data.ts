import { ArticleModel } from '../models/article.model';

export const articles: ArticleModel[] = [
  {
    id: 1,
    titre: 'titre1',
    slug: 'titre1-slug',
    contenu:
      'Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor ',
    date_creation: new Date('01/01/2027'),
    date_maj: new Date('01/01/2027'),
    publie: true,
  },
  {
    id: 2,
    titre: 'titre2',
    slug: 'titre2-slug',
    contenu:
      'Quisque eu mauris nec lectus porta tempor vitae gravida nulla. Pellentesque iaculis tempus nunc, vitae blandit dolor feugiat sit amet. Nunc ullamcorper quam eu malesuada tempor. Fusce vulputate condimentum aliquet. Orci varius natoque penatibus et',
    date_creation: new Date('01/01/2027'),
    date_maj: new Date('01/01/2027'),
    publie: false,
  },
  {
    id: 3,
    titre: 'titre3',
    slug: 'titre3-slug',
    contenu:
      'Etiam ac elit euismod, tempor massa quis, iaculis velit. Vivamus rutrum tincidunt ante at egestas. Duis at hendrerit leo. Cras at libero efficitur, hendrerit eros euismod, iaculis ligula. Aenean ut metus tincidunt, dignissim mi accumsan, pretium',
    date_creation: new Date('01/01/2027'),
    date_maj: new Date('01/01/2027'),
    publie: true,
  },
  {
    id: 4,
    titre: 'titre4',
    slug: 'titre4-slug',
    contenu:
      'Donec aliquam massa enim, sed consectetur orci fringilla egestas. Quisque quis turpis rutrum sapien lacinia aliquet. Fusce ut elit odio. Integer tellus ipsum, vestibulum nec tempor ut, tincidunt non lectus. Integer mi arcu, efficitur auctor turpis',
    date_creation: new Date('01/01/2027'),
    date_maj: new Date('01/01/2027'),
    publie: true,
  },
];



