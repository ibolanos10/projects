import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { BackendService } from '../../services/backend.service';
import { NavComponent } from '../nav/nav.component';

@Component({
  imports: [
    FormsModule,
    NavComponent
  ],
  selector: 'app-header',
  styleUrl: './header.component.css',
  templateUrl: './header.component.html',
})
export class HeaderComponent {

  localUser: string = '';

  constructor(private backendService: BackendService) {
    this.backendService.user.subscribe(data => {
      this.localUser = data;
    });
  }

  fieldName: string = '';

  changeName(): void {
    this.backendService.changeUser(this.fieldName);
    this.fieldName = '';
  }

}
