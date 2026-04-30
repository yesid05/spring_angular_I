import { Component } from '@angular/core';
import { TopHeaderComponent } from '../../common/top-header/top-header.component';
import { NavbarComponent } from "../../common/navbar/navbar.component";
import { DpDatePickerModule } from 'ng2-date-picker';
import { HotelListComponent } from "../hotel-list/hotel-list.component";
import { IHotelDisponible, IHotelServicio } from '../../../interface/hotelResponse';
import { HotelServ } from '../../../services/hotel.service';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [
    TopHeaderComponent, 
    NavbarComponent, 
    DpDatePickerModule, 
    HotelListComponent,
    ReactiveFormsModule
  ],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {

  fechaConfig = {
    format: 'YYYY-MM-DD'
  }
  hotelDisponibleList:IHotelDisponible[] = [];
  hotelServicioList:IHotelServicio[] = [];

  formulario: FormGroup;

  constructor(private hotelServ:HotelServ,private formBuilder: FormBuilder){
    
    this.formulario = this.formBuilder.group({
      txtFechaInicio: [''],
      txtFechaFin: [''],
      txtLugar: [''],
      txtPasajero: ['']
    });

  }

  cargarDatosArrayHotel(data:any):void{

    this.hotelDisponibleList=data;
    this.cargarDatosServicios();

  }

  cargarDatosHotelesDisponibles():void{ 

    const{txtFechaInicio,txtFechaFin,txtLugar,txtPasajero} = this.formulario.value;

    this.hotelServ.darHotelesDisponibles(txtFechaInicio,txtFechaFin,txtLugar,txtPasajero)
      .subscribe((data:any) => {
        console.log(data);
        this.cargarDatosArrayHotel(data);
      });

    
  }

  cargarDatosServicios():void{

    let idHotelArray:string[]=[]
    this.hotelDisponibleList.forEach((unHotel:IHotelDisponible) => {
      idHotelArray.push(unHotel.hotelId.toString());
    })

    this.hotelServ.darServiciosPorHotel(idHotelArray.toString())
      .subscribe((data:any) => {
        console.log(data);
        this.hotelServicioList = data;
      })

  }

  cargarDatosBuscarHotelPornombre(unNombre:string):void{

    this.hotelServ.darHotelPorNombre(unNombre)
      .subscribe((data:any) => {
        console.log(data);
        this.cargarDatosArrayHotel(data);
      })
  }


  

}
