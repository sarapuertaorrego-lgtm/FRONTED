import { Component } from '@angular/core';
import { FestivoService } from '../services/festivo.service';
import { FestivoDelAnioResponse } from '../models/FestivoDelAnioResponse';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  paisId: number = 1;
  fecha: string = '';
  resultadoValidacion: string = '';
  anio: number = new Date().getFullYear();
  festivos: FestivoDelAnioResponse[] = [];
  loadingValidacion: boolean = false;
  loadingListado: boolean = false;

  constructor(private festivoService: FestivoService) {}

  validarFecha(): void {
    if (!this.fecha) {
      this.resultadoValidacion = 'Por favor ingresa una fecha';
      return;
    }

    this.loadingValidacion = true;
    interface ValidacionResponse { mensaje?: string }
    this.festivoService.validarFestivo(this.paisId, this.fecha).subscribe({
      next: (response: ValidacionResponse) => {
        this.resultadoValidacion = response?.mensaje ?? 'Respuesta inesperada del servidor';
        this.loadingValidacion = false;
      },
      error: (_error) => {
        this.resultadoValidacion = 'Error al conectar con el servidor';
        this.loadingValidacion = false;
      }
    });
  }

  listarFestivos(): void {
    this.loadingListado = true;
    this.festivoService.obtenerFestivosPorAnio(this.paisId, this.anio).subscribe({
      next: (festivos: FestivoDelAnioResponse[]) => {
        this.festivos = festivos;
        this.loadingListado = false;
      },
      error: (error) => {
        this.loadingListado = false;
      }
    });
  }

  limpiarValidacion(): void {
    this.resultadoValidacion = '';
    this.fecha = '';
  }

  limpiarListado(): void {
    this.festivos = [];
  }
}