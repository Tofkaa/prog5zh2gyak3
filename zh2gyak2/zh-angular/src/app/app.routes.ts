import { Routes } from '@angular/router';
import {ToursPage} from './components/tours-page/tours-page';


export const routes: Routes = [
  {path: 'tours', component: ToursPage},
  {path: '', redirectTo: 'tours', pathMatch: 'full'}
];
