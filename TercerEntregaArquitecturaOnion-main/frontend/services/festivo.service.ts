import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FestivoDelAnioResponse } from '../models/FestivoDelAnioResponse';

@Injectable({
  providedIn: 'root'
})
export class FestivoService {
  private apiUrl = 'http://localhost:8080/api/festivos';

  constructor(private http: HttpClient) { }

  validarFestivo(paisId: number, fecha: string): Observable<any> {
    const params = new HttpParams()
      .set('paisId', paisId.toString())
      .set('fecha', fecha);
    return this.http.get(`${this.apiUrl}/validar`, { params });
  }

  obtenerFestivosPorAnio(paisId: number, anio: number): Observable<FestivoDelAnioResponse[]> {
    const params = new HttpParams()
      .set('paisId', paisId.toString())
      .set('anio', anio.toString());
    return this.http.get<FestivoDelAnioResponse[]>(`${this.apiUrl}/por-anio`, { params });
  }
}