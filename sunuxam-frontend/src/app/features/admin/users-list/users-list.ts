import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../../core/services/user.service';
import { User } from '../../../core/models/user.model';

@Component({
  selector: 'app-users-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './users-list.html',
  styleUrl: './users-list.css'
})
export class UsersList implements OnInit {

  users: User[] = [];
  loading = true;
  showForm = false;
  modeEdition = false;
  userEnEditionId: number | null = null;

  nom = '';
  prenom = '';
  email = '';
  telephone = '';
  role: 'CANDIDAT' | 'ADMIN' = 'CANDIDAT';

  constructor(
    private userService: UserService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.loading = true;
    this.userService.getAll().subscribe({
      next: (data) => {
        this.users = data;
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

  ouvrirEdition(user: User): void {
    this.nom = user.nom;
    this.prenom = user.prenom;
    this.email = user.email;
    this.telephone = user.telephone;
    this.role = user.role;
    this.userEnEditionId = user.id;
    this.modeEdition = true;
    this.showForm = true;
  }

  annuler(): void {
    this.showForm = false;
    this.resetForm();
  }

  enregistrer(): void {
    const data = {
      nom: this.nom,
      prenom: this.prenom,
      email: this.email,
      telephone: this.telephone,
      role: this.role
    };

    const request = this.modeEdition
      ? this.userService.update(this.userEnEditionId!, data)
      : this.userService.create(data);

    request.subscribe({
      next: () => {
        this.showForm = false;
        this.resetForm();
        this.loadUsers();
      },
      error: (err) => alert(err.error?.message || 'Erreur lors de l\'enregistrement.')
    });
  }

  supprimer(id: number): void {
    if (!confirm('Supprimer cet utilisateur ?')) return;

    this.userService.delete(id).subscribe({
      next: () => this.loadUsers(),
      error: () => alert('Erreur lors de la suppression.')
    });
  }

  private resetForm(): void {
    this.nom = '';
    this.prenom = '';
    this.email = '';
    this.telephone = '';
    this.role = 'CANDIDAT';
    this.userEnEditionId = null;
  }
}
