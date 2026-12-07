import {Component, input, output} from '@angular/core';
import {TourDto} from '../../core/model/tour.model';

@Component({
  selector: 'app-tour-list',
  templateUrl: './tour-list.html',
})
export class TourList {
  readonly tours = input.required<TourDto[]>();
  readonly selectedId = input<number | null>(null);
  readonly edit = output<TourDto>();
  readonly remove = output<TourDto>();
}
