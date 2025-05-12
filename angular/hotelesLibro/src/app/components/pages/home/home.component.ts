import { Component } from '@angular/core';
import { TopHeaderComponent } from '../../common/top-header/top-header.component';
import { NavbarComponent } from "../../common/navbar/navbar.component";
import { DpDatePickerModule } from 'ng2-date-picker';
import { HotelListComponent } from "../hotel-list/hotel-list.component";

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [TopHeaderComponent, NavbarComponent, DpDatePickerModule, HotelListComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {

  fechaConfig = {
    format: 'YYYY-MM-DD'
  }

}
