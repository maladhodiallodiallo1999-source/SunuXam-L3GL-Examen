import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Candidature } from '../models/candidature.model';

@Injectable({
  providedIn: 'root'
})
export class CandidatureService {

  private apiUrl = `${environment.apiUrl}/candidatures`;

  constructor(private http: HttpClient) {}

  deposer(candidatId: number, concoursId: number, cv: File, photo: File, diplome: File): Observable<Candidature> {
    const formData = new FormData();
    formData.append('candidatId', candidatId.toString());
    formData.append('concoursId', concoursId.toString());
    formData.append('cv', cv);
    formData.append('photo', photo);
    formData.append('diplome', diplome);

    return this.http.post<Candidature>(`${this.apiUrl}/deposer`, formData);
  }

  getByCandidat(candidatId: number): Observable<Candidature[]> {
    return this.http.get<Candidature[]>(`${this.apiUrl}/candidat/${candidatId}`);
  }

  getByConcours(concoursId: number): Observable<Candidature[]> {
    return this.http.get<Candidature[]>(`${this.apiUrl}/concours/${concoursId}`);
  }

  changerStatut(id: number, statut: string): Observable<Candidature> {
    return this.http.patch<Candidature>(`${this.apiUrl}/${id}/statut?statut=${statut}`, {});
  }
}
