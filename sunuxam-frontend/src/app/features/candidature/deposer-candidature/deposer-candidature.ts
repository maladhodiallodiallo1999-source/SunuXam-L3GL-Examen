import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { CandidatureService } from '../../../core/services/candidature.service';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-deposer-candidature',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './deposer-candidature.html',
  styleUrl: './deposer-candidature.css'
})
export class DeposerCandidature {

  concoursId!: number;
  cvFile: File | null = null;
  photoFile: File | null = null;
  diplomeFile: File | null = null;
  errorMessage = '';
  successMessage = '';
  loading = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private candidatureService: CandidatureService,
    private authService: AuthService,
    private cdr: ChangeDetectorRef
  ) {
    this.concoursId = Number(this.route.snapshot.paramMap.get('concoursId'));
  }

  onFileSelected(event: Event, type: 'cv' | 'photo' | 'diplome'): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      const file = input.files[0];
      if (type === 'cv') this.cvFile = file;
      if (type === 'photo') this.photoFile = file;
      if (type === 'diplome') this.diplomeFile = file;
    }
  }

  onSubmit(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (!this.cvFile || !this.photoFile || !this.diplomeFile) {
      this.errorMessage = 'Veuillez sélectionner les 3 fichiers requis (CV, photo, diplôme).';
      return;
    }

    const user = this.authService.getCurrentUser();
    if (!user) {
      this.errorMessage = 'Vous devez être connecté.';
      return;
    }

    this.loading = true;

    this.candidatureService.deposer(user.id, this.concoursId, this.cvFile, this.photoFile, this.diplomeFile)
      .subscribe({
        next: () => {
          this.successMessage = 'Candidature déposée avec succès !';
          this.loading = false;
          this.cdr.detectChanges();
          setTimeout(() => this.router.navigate(['/concours']), 1500);
        },
        error: (err) => {
          this.errorMessage = err.error?.message || 'Erreur lors du dépôt de la candidature.';
          this.loading = false;
          this.cdr.detectChanges();
        }
      });
  }
}
