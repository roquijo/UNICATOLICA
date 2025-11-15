import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class TokenService {
  private readonly TOKEN_KEY = 'access_token';
  private readonly TOKEN_EXPIRATION_KEY = 'token_expiration';

  setToken(token: string): void {
    localStorage.setItem(this.TOKEN_KEY, token);
  }

  getToken(): string | null {
    return localStorage.getItem(this.TOKEN_KEY);
  }

  clearToken(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem(this.TOKEN_EXPIRATION_KEY);
  }

  setTokenExpiration(expiresIn: number): void {
    // Calcular la fecha de expiración (expiresIn está en segundos)
    const expirationTime = Date.now() + (expiresIn * 1000);
    localStorage.setItem(this.TOKEN_EXPIRATION_KEY, expirationTime.toString());
  }

  hasValidToken(): boolean {
    const token = this.getToken();
    if (!token) {
      return false;
    }

    const expirationTime = localStorage.getItem(this.TOKEN_EXPIRATION_KEY);
    if (!expirationTime) {
      return false;
    }

    // Verificar si el token no ha expirado (con un margen de 60 segundos)
    const now = Date.now();
    const expiration = parseInt(expirationTime, 10);
    return now < (expiration - 60000); // 60 segundos de margen
  }
}

