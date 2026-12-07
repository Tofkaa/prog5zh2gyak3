import { Component } from '@angular/core';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-header',
  templateUrl: './header.html',
  imports: [
    RouterLink
  ]
})
export class Header {
  protected readonly title = 'Túraklub – F94IKY';
}
