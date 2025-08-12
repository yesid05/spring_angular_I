import { Component,Input, OnChanges, OnInit } from '@angular/core';
import { IHotelDisponible, IHotelServicio } from '../../../interface/hotelResponse';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-hotel-list',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './hotel-list.component.html',
  styleUrl: './hotel-list.component.css'
})
export class HotelListComponent implements OnChanges{

  @Input() hotelDisponibleList:IHotelDisponible[]=[];
  @Input() hotelServicioList:IHotelServicio[]=[];

  opcionesOrdenar:any[] = [
    {"id":0,"nombre":"Mayor a menor precio"},
    {"id":1,"nombre":"Menor a mayor precio"}
  ]
  slcOrdenar:string = "0";

  opcionesPrecio:any[]=[];
  slcPrecio:string="0";
  
  txtNombre:string = "";

  constructor(){}

  buscarHotelPorNombre():void{
    this.hotelDisponibleList = this.hotelDisponibleFilter(this.txtNombre);
  }

  hotelDisponibleSort():void{
    console.log(this.slcOrdenar);
    this.hotelDisponibleList.sort((a,b)=> a.hotelPrecio - b.hotelPrecio);
  }

  hotelDisponibleFilter(unNombre:string){
    return this.hotelDisponibleList.filter((unHotel) => {
      return unHotel.hotelNombre.toLowerCase().indexOf(unNombre.toLowerCase()) > -1;
    });
  }

  cargarOpcionesPrecio():void{

    let precioArray:any[]=[];

    this.hotelDisponibleList.forEach((unHotel,index,array) => {
      precioArray.push({"id":index,"precio":unHotel.hotelPrecio});
    })

    this.opcionesPrecio=[...new Set(precioArray)];
  }

  ngOnChanges() {
    this.cargarOpcionesPrecio();
    console.log(this.opcionesPrecio);
  }

}
