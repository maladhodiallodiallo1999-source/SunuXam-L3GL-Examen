import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Epreuve } from '../models/epreuve.model';

@Injectable({
  providedIn: 'root'
})
export class EpreuveService {

  private apiUrl = `${environment.apiUrl}/concours`;

  constructor(private http: HttpClient) {}

  getByConcours(concoursId: number): Observable<Epreuve[]> {
    return this.http.get<Epreuve[]>(`${this.apiUrl}/${concoursId}/epreuves`);
  }

  create(concoursId: number, data: Partial<Epreuve>): Observable<Epreuve> {
    return this.http.post<Epreuve>(`${this.apiUrl}/${concoursId}/epreuves`, data);
  }

  update(concoursId: number, id: number, data: Partial<Epreuve>): Observable<Epreuve> {
    return this.http.put<Epreuve>(`${this.apiUrl}/${concoursId}/epreuves/${id}`, data);
  }

  delete(concoursId: number, id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${concoursId}/epreuves/${id}`);
  }
}
