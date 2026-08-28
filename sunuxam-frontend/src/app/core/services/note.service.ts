import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Note } from '../models/note.model';

@Injectable({
  providedIn: 'root'
})
export class NoteService {

  private apiUrl = `${environment.apiUrl}/notes`;

  constructor(private http: HttpClient) {}

  saisir(data: { candidatureId: number; epreuveId: number; valeur: number }): Observable<Note> {
    return this.http.post<Note>(this.apiUrl, data);
  }

  getByCandidature(candidatureId: number): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.apiUrl}/candidature/${candidatureId}`);
  }
}
