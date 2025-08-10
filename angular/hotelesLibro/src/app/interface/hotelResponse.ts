export interface IHotelDisponible{
    hotelId:number,
    hotelNombre:string,
    hotelImagen:string,
    hotelCiudad:string,
    hotelDireccion:string,
    hotelDescripcion:string,
    hotelPrecio:number,
    hotelCritica: IHotelCritica[]
}

export interface IHotel{
    id:number,
    direccion:{
        id:number,
        calle:string,
        numero:number,
        ciudad:{
            id:number,
            nombre:string,
            pais:{
                id:number,
                nombre:string
            }
        }
    },
    nombre:string,
    descripcion:string,
    servicios:Array<{id:number,nombre:string}>,
    criticas:Array<{id:number,calificacion:number,descripcion:string}>
}

export interface IHotelImagen{
    id:number,
    ruta:string,
    principal:boolean
}

export interface IHotelHabitacion{
    id:number,
    numero:string,
    descripcion:string,
    precio:number,
    numeroPasajero:number,
    ocupada:boolean
}

export interface IHotelServicio{
    id:number,
    nombre:string,
    servicios:Array<{id:number,nombre:string}>
}

export interface IHotelCritica{
    hotelCalificacion:number,
    hotelDescripcion:string
}