import { Component } from '@angular/core';
import { TopHeaderComponent } from '../../common/top-header/top-header.component';
import { NavbarComponent } from "../../common/navbar/navbar.component";

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [TopHeaderComponent, NavbarComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {

}
