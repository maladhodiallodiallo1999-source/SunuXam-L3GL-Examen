import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { CandidatureService } from '../../../core/services/candidature.service';
import { AuthService } from '../../../core/services/auth.service';
import { Candidature } from '../../../core/models/candidature.model';

@Component({
  selector: 'app-mes-candidatures',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './mes-candidatures.html',
  styleUrl: './mes-candidatures.css'
})
export class MesCandidatures implements OnInit {

  candidatures: Candidature[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private candidatureService: CandidatureService,
    private authService: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    if (!user) {
      this.errorMessage = 'Vous devez être connecté.';
      this.loading = false;
      return;
    }

    this.candidatureService.getByCandidat(user.id).subscribe({
      next: (data) => {
        this.candidatures = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Impossible de charger vos candidatures.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  statutBadgeClass(statut: string): string {
    switch (statut) {
      case 'ADMIS': return 'bg-success';
      case 'REFUSE': return 'bg-danger';
      case 'DOSSIER_COMPLET': return 'bg-info';
      case 'EN_DELIBERATION': return 'bg-warning';
      default: return 'bg-secondary';
    }
  }
}
