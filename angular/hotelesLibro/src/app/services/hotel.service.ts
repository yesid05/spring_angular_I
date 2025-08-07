import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";

@Injectable({
    providedIn: 'root'
})
export class HotelServ{

    private apiURL = "http://127.0.0.1:8080/api/";
    
    constructor(private http: HttpClient){}

    darHotelesDisponibles(fechaInicio:string,fechaFin:string,unaCiudad:string,unNumeroPasajero:number){
        return this.http.post<any[]>(this.apiURL+"hotel/",{fechaInicio,fechaFin,unaCiudad,unNumeroPasajero});    
    }

    darHotelPorId(id:number){
        return this.http.get<any>(`${this.apiURL}hotel/${id}`);
    }

    darImagenesPorHotel(id:number){
        return this.http.get<any[]>(`${this.apiURL}hotel/${id}/imagenes`);
    }

    darHabitacionPorHotel(id:number,fechaInicio:string,fechaFin:string){
        return this.http.post<any[]>(`${this.apiURL}hotel/${id}/habitaciones`,{id,fechaInicio,fechaFin});
    }

    darHotelPorNombre(nombre:string){
        return this.http.post<any[]>(this.apiURL+"hotel/nombre",{nombre});  
    }

    darServiciosPorHotel(id:string){
        return this.http.get<any[]>(`${this.apiURL}servicio/${id}`);  
    }

    darCriticasPorHotel(id:string){
        return this.http.get<any[]>(`${this.apiURL}critica/${id}`);  
    }
}