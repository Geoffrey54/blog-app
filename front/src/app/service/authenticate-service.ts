import { inject, Service, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../api-url';

@Service()
export class AuthenticateService {
  private httpClient = inject(HttpClient);
  public token = signal<string | null>(null);

  public login(username: string, password: string): Observable<string> {
    return this.httpClient.post(
      `${API_URL}/login`,
      {
        login: username,
        password: password,
      },
      { responseType: 'text' },
    );
  }
}
