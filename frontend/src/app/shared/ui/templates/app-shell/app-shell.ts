import { Component, inject } from '@angular/core';
import { Router, RouterOutlet } from '@angular/router';

import { NAVIGATION_SECTIONS } from '../../../../config/navigation.config';
import { AuthService } from '../../../../core/auth/infrastructure/auth.service';
import { SessionService } from '../../../services/session.service';
import { SideMenu } from '../../organisms/side-menu/side-menu';

@Component({
  selector: 'app-shell',
  standalone: true,
  imports: [RouterOutlet, SideMenu],
  templateUrl: './app-shell.html',
  styleUrl: './app-shell.scss'
})
export class AppShell {
  protected readonly sections = NAVIGATION_SECTIONS;
  private readonly authService = inject(AuthService);
  private readonly session = inject(SessionService);
  private readonly router = inject(Router);

  logout(): void {
    this.authService.logout().subscribe({
      next: () => void this.router.navigate(['/login']),
      error: () => {
        this.session.clear();
        void this.router.navigate(['/login']);
      }
    });
  }
}
