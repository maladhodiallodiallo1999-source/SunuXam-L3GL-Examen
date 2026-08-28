import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ConcoursService } from '../../../core/services/concours.service';
import { AuthService } from '../../../core/services/auth.service';
import { Concours } from '../../../core/models/concours.model';

@Component({
  selector: 'app-concours-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './concours-list.html',
  styleUrl: './concours-list.css'
})
export class ConcoursList implements OnInit {

  concoursListe: Concours[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private concoursService: ConcoursService,
    public authService: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.concoursService.getAll().subscribe({
      next: (data) => {
        this.concoursListe = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.errorMessage = 'Impossible de charger les concours.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  logout(): void {
    this.authService.logout();
    window.location.href = '/login';
  }
}
