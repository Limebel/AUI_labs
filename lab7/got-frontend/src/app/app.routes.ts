import { Routes } from '@angular/router';
import { CategoryListComponent } from './categories/category-list/category-list.component';
import {CategoryCreateComponent} from './categories/category-create/category-create';

export const routes: Routes = [
  { path: 'categories', component: CategoryListComponent },
  { path: 'categories/new', component: CategoryCreateComponent },
  { path: '', redirectTo: 'categories', pathMatch: 'full' }
];
