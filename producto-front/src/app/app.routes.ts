import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { ListProductsComponent } from './components/list-products/list-products.component';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: '', component: ListProductsComponent },
  { path: '**', redirectTo: '' }
];
