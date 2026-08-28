export interface Candidature {
  id: number;
  candidatId: number;
  candidatNomComplet: string;
  concoursId: number;
  concoursTitre: string;
  statut: string;
  resultat: string | null;
}
