import { Component, EventEmitter, Output } from '@angular/core';
import { FormBuilder, FormGroup, ɵInternalFormsSharedModule, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [ɵInternalFormsSharedModule, ReactiveFormsModule],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent {

  @Output() nombreHotel = new EventEmitter<string>();

  formulario: FormGroup;

  constructor(private formBuilder: FormBuilder){
    this.formulario = this.formBuilder.group({
      txtBuscar: ['']
    })
  }

  enviarNombreHotel():void{
    const {txtBuscar} = this.formulario.value;
    console.log(txtBuscar);
    this.nombreHotel.emit(txtBuscar);
  }

}
