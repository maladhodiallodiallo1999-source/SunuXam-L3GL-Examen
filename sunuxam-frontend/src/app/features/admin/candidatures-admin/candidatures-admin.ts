import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ConcoursService } from '../../../core/services/concours.service';
import { CandidatureService } from '../../../core/services/candidature.service';
import { EpreuveService } from '../../../core/services/epreuve.service';
import { NoteService } from '../../../core/services/note.service';
import { Concours } from '../../../core/models/concours.model';
import { Candidature } from '../../../core/models/candidature.model';
import { Epreuve } from '../../../core/models/epreuve.model';
import { Note } from '../../../core/models/note.model';

@Component({
  selector: 'app-candidatures-admin',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './candidatures-admin.html',
  styleUrl: './candidatures-admin.css'
})
export class CandidaturesAdmin implements OnInit {

  concoursListe: Concours[] = [];
  concoursSelectionneId: number | null = null;
  candidatures: Candidature[] = [];
  epreuves: Epreuve[] = [];

  candidatureSelectionnee: Candidature | null = null;
  notes: Note[] = [];
  noteEpreuveId: number | null = null;
  noteValeur: number | null = null;

  statuts = ['EN_ATTENTE', 'DOSSIER_COMPLET', 'ADMIS', 'REFUSE', 'EN_DELIBERATION'];

  constructor(
    private concoursService: ConcoursService,
    private candidatureService: CandidatureService,
    private epreuveService: EpreuveService,
    private noteService: NoteService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.concoursService.getAll().subscribe({
      next: (data) => {
        this.concoursListe = data;
        this.cdr.detectChanges();
      }
    });
  }

  onConcoursChange(): void {
    if (!this.concoursSelectionneId) {
      this.candidatures = [];
      this.epreuves = [];
      return;
    }

    this.candidatureService.getByConcours(this.concoursSelectionneId).subscribe({
      next: (data) => {
        this.candidatures = data;
        this.cdr.detectChanges();
      }
    });

    this.epreuveService.getByConcours(this.concoursSelectionneId).subscribe({
      next: (data) => {
        this.epreuves = data;
        this.cdr.detectChanges();
      }
    });
  }

  changerStatut(candidature: Candidature, nouveauStatut: string): void {
    this.candidatureService.changerStatut(candidature.id, nouveauStatut).subscribe({
      next: () => this.onConcoursChange(),
      error: () => alert('Erreur lors du changement de statut.')
    });
  }

  ouvrirNotes(candidature: Candidature): void {
    this.candidatureSelectionnee = candidature;
    this.loadNotes();
  }

  fermerNotes(): void {
    this.candidatureSelectionnee = null;
    this.notes = [];
  }

  loadNotes(): void {
    if (!this.candidatureSelectionnee) return;

    this.noteService.getByCandidature(this.candidatureSelectionnee.id).subscribe({
      next: (data) => {
        this.notes = data;
        this.cdr.detectChanges();
      }
    });
  }

  saisirNote(): void {
    if (!this.candidatureSelectionnee || this.noteEpreuveId === null || this.noteValeur === null) return;

    this.noteService.saisir({
      candidatureId: this.candidatureSelectionnee.id,
      epreuveId: this.noteEpreuveId,
      valeur: this.noteValeur
    }).subscribe({
      next: () => {
        this.noteEpreuveId = null;
        this.noteValeur = null;
        this.loadNotes();
      },
      error: () => alert('Erreur lors de la saisie de la note.')
    });
  }
}
