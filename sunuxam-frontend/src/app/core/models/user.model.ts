export interface User {
  id: number;
  nom: string;
  prenom: string;
  email: string;
  telephone: string;
  role: 'CANDIDAT' | 'ADMIN';
}

export interface AuthResponse {
  id: number;
  token: string;
  email: string;
  nom: string;
  prenom: string;
  role: string;
}
