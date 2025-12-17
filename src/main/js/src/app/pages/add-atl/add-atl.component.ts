import { Component } from '@angular/core';
import { AtlFormComponent } from '../../components/atl/atl-form.component';
import { ContainerComponent } from '@coreui/angular';

@Component({
  selector: 'app-add-atl',
  standalone: true,
  imports: [ContainerComponent, AtlFormComponent],
  templateUrl: './add-atl.component.html'
})
export class AddAtlComponent { }
