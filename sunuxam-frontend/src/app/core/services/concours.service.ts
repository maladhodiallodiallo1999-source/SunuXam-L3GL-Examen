import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Concours } from '../models/concours.model';

@Injectable({
  providedIn: 'root'
})
export class ConcoursService {

  private apiUrl = `${environment.apiUrl}/concours`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Concours[]> {
    return this.http.get<Concours[]>(this.apiUrl);
  }

  getById(id: number): Observable<Concours> {
    return this.http.get<Concours>(`${this.apiUrl}/${id}`);
  }

  create(data: Partial<Concours>): Observable<Concours> {
    return this.http.post<Concours>(this.apiUrl, data);
  }

  update(id: number, data: Partial<Concours>): Observable<Concours> {
    return this.http.put<Concours>(`${this.apiUrl}/${id}`, data);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  publierResultats(id: number): Observable<void> {
    return this.http.patch<void>(`${this.apiUrl}/${id}/publier-resultats`, {});
  }
}
