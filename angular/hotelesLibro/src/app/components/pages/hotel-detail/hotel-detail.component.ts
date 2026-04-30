import { AfterViewChecked, Component, Input, NgModule, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DpDatePickerModule } from 'ng2-date-picker';
import { ActivatedRoute } from '@angular/router';
import { FormsModule } from '@angular/forms';

import { HotelServ } from '../../../services/hotel.service';
import { IHotel, IHotelCritica, IHotelHabitacion, IHotelImagen } from '../../../interface/hotelResponse';
import { TopHeaderComponent } from '../../common/top-header/top-header.component';
import { NavbarComponent } from '../../common/navbar/navbar.component';

@Component({
  selector: 'app-hotel-detail',
  standalone: true,
  imports: [
    TopHeaderComponent,
    NavbarComponent,
    DpDatePickerModule,
    CommonModule,
    FormsModule
],
  templateUrl: './hotel-detail.component.html',
  styleUrl: './hotel-detail.component.css'
})
export class HotelDetailComponent implements OnInit, AfterViewChecked {

  @Input() id!:string;

  hotel!:IHotel
  imagen:IHotelImagen[]=[];
  habitacion:IHotelHabitacion[]=[];
  critica:IHotelCritica[]=[];

  fechaConfig = {
    format: 'YYYY-MM-DD'
  }
  txtFechaInicio!:string;
  txtFechaFin!:string;

  constructor(private hotelServ:HotelServ,private routes: ActivatedRoute){}

  cargarDatosHotel():void{
    this.hotelServ.darHotelPorId(Number(this.id))
      .subscribe((data:any) => {
        console.log(data);
        this.hotel = data;
      });
    
    this.hotelServ.darImagenesPorHotel(Number(this.id))
      .subscribe((data:any) => {
      console.log(data);
      this.imagen = data
    });    

    this.hotelServ.darCriticasPorHotel(this.id)
      .subscribe((data:any) => {
        console.log(data);
        this.critica=data;
      });

    this.verHabitaciones();
    
  }

  verHabitaciones():void{
    this.hotelServ.darHabitacionPorHotel(Number(this.id),this.txtFechaInicio,this.txtFechaFin)
      .subscribe((data:any) => {
        console.log(data);
        this.habitacion = data
    });
  }

  ngOnInit() {

    this.routes.queryParams
      .subscribe((params => {
        console.log(params);
        this.txtFechaInicio=params['fechaInicio'];
        this.txtFechaFin=params['fechaFin'];
      }));

    this.cargarDatosHotel();
    
  }

  ngAfterViewChecked() {
   // this.cargarDatosHotel();
  }

}
