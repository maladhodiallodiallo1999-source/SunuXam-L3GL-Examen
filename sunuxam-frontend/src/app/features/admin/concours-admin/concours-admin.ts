import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ConcoursService } from '../../../core/services/concours.service';
import { EpreuveService } from '../../../core/services/epreuve.service';
import { Concours } from '../../../core/models/concours.model';
import { Epreuve } from '../../../core/models/epreuve.model';

@Component({
  selector: 'app-concours-admin',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './concours-admin.html',
  styleUrl: './concours-admin.css'
})
export class ConcoursAdmin implements OnInit {

  concoursListe: Concours[] = [];
  loading = true;
  showForm = false;
  modeEdition = false;
  concoursEnEditionId: number | null = null;

  titre = '';
  description = '';
  dateLimite = '';
  dateDeliberation = '';

  // Gestion des épreuves
  concoursSelectionne: Concours | null = null;
  epreuves: Epreuve[] = [];
  showEpreuveForm = false;
  epreuveModeEdition = false;
  epreuveEnEditionId: number | null = null;
  epreuveNom = '';
  epreuveCoefficient: number | null = null;
  epreuveDureeMinutes: number | null = null;

  constructor(
    private concoursService: ConcoursService,
    private epreuveService: EpreuveService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadConcours();
  }

  loadConcours(): void {
    this.loading = true;
    this.concoursService.getAll().subscribe({
      next: (data) => {
        this.concoursListe = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  ouvrirCreation(): void {
    this.resetForm();
    this.modeEdition = false;
    this.showForm = true;
  }

  ouvrirEdition(concours: Concours): void {
    this.titre = concours.titre;
    this.description = concours.description;
    this.dateLimite = concours.dateLimite;
    this.dateDeliberation = concours.dateDeliberation;
    this.concoursEnEditionId = concours.id;
    this.modeEdition = true;
    this.showForm = true;
  }

  annuler(): void {
    this.showForm = false;
    this.resetForm();
  }

  enregistrer(): void {
    const data = {
      titre: this.titre,
      description: this.description,
      dateLimite: this.dateLimite,
      dateDeliberation: this.dateDeliberation
    };

    const request = this.modeEdition
      ? this.concoursService.update(this.concoursEnEditionId!, data)
      : this.concoursService.create(data);

    request.subscribe({
      next: () => {
        this.showForm = false;
        this.resetForm();
        this.loadConcours();
      },
      error: () => alert('Erreur lors de l\'enregistrement du concours.')
    });
  }

  supprimer(id: number): void {
    if (!confirm('Supprimer ce concours ?')) return;

    this.concoursService.delete(id).subscribe({
      next: () => this.loadConcours(),
      error: () => alert('Erreur lors de la suppression.')
    });
  }

  publierResultats(id: number): void {
    if (!confirm('Publier les résultats de ce concours ? Cette action est irréversible.')) return;

    this.concoursService.publierResultats(id).subscribe({
      next: () => {
        alert('Résultats publiés avec succès !');
        this.loadConcours();
      },
      error: () => alert('Erreur lors de la publication.')
    });
  }

  // --- Gestion des épreuves ---

  gererEpreuves(concours: Concours): void {
    this.concoursSelectionne = concours;
    this.loadEpreuves();
  }

  fermerEpreuves(): void {
    this.concoursSelectionne = null;
    this.epreuves = [];
    this.showEpreuveForm = false;
  }

  loadEpreuves(): void {
    if (!this.concoursSelectionne) return;

    this.epreuveService.getByConcours(this.concoursSelectionne.id).subscribe({
      next: (data) => {
        this.epreuves = data;
        this.cdr.detectChanges();
      },
      error: () => this.cdr.detectChanges()
    });
  }

  ouvrirCreationEpreuve(): void {
    this.resetEpreuveForm();
    this.epreuveModeEdition = false;
    this.showEpreuveForm = true;
  }

  ouvrirEditionEpreuve(epreuve: Epreuve): void {
    this.epreuveNom = epreuve.nom;
    this.epreuveCoefficient = epreuve.coefficient;
    this.epreuveDureeMinutes = epreuve.dureeMinutes;
    this.epreuveEnEditionId = epreuve.id;
    this.epreuveModeEdition = true;
    this.showEpreuveForm = true;
  }

  annulerEpreuve(): void {
    this.showEpreuveForm = false;
    this.resetEpreuveForm();
  }

  enregistrerEpreuve(): void {
    if (!this.concoursSelectionne || this.epreuveCoefficient === null || this.epreuveDureeMinutes === null) return;

    const data = {
      nom: this.epreuveNom,
      coefficient: this.epreuveCoefficient,
      dureeMinutes: this.epreuveDureeMinutes
    };

    const request = this.epreuveModeEdition
      ? this.epreuveService.update(this.concoursSelectionne.id, this.epreuveEnEditionId!, data)
      : this.epreuveService.create(this.concoursSelectionne.id, data);

    request.subscribe({
      next: () => {
        this.showEpreuveForm = false;
        this.resetEpreuveForm();
        this.loadEpreuves();
      },
      error: () => alert('Erreur lors de l\'enregistrement de l\'épreuve.')
    });
  }

  supprimerEpreuve(id: number): void {
    if (!this.concoursSelectionne || !confirm('Supprimer cette épreuve ?')) return;

    this.epreuveService.delete(this.concoursSelectionne.id, id).subscribe({
      next: () => this.loadEpreuves(),
      error: () => alert('Erreur lors de la suppression.')
    });
  }

  private resetForm(): void {
    this.titre = '';
    this.description = '';
    this.dateLimite = '';
    this.dateDeliberation = '';
    this.concoursEnEditionId = null;
  }

  private resetEpreuveForm(): void {
    this.epreuveNom = '';
    this.epreuveCoefficient = null;
    this.epreuveDureeMinutes = null;
    this.epreuveEnEditionId = null;
  }
}
