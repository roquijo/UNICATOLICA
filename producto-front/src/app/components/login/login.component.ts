import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  clientId: string = '';
  clientSecret: string = '';
  loading: boolean = false;
  error: string | null = null;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onSubmit(): void {
    if (!this.clientId || !this.clientSecret) {
      this.error = 'Por favor, completa todos los campos';
      return;
    }

    this.loading = true;
    this.error = null;

    this.authService.login(this.clientId, this.clientSecret).subscribe({
      next: () => {
        this.loading = false;
        // Redirigir a la lista de productos después del login exitoso
        this.router.navigate(['/']);
      },
      error: (err) => {
        this.loading = false;
        this.error = 'Error al autenticarse. Verifica tus credenciales.';
        console.error('Error de autenticación:', err);
      }
    });
  }
}

