import { Routes } from '@angular/router';
import { HomeComponent } from './components/pages/home/home.component';
import { HotelDetailComponent } from './components/pages/hotel-detail/hotel-detail.component';

export const routes: Routes = [
  {path: '', component: HomeComponent},
  {path: 'hotel/:id', component: HotelDetailComponent},
];
