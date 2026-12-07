import {Component, effect, input, output} from '@angular/core';
import {SaveTourRequest, TourDto} from '../../core/model/tour.model';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';

@Component({
  selector: 'app-tour-form',
  templateUrl: './tour-form.html',
  imports: [
    ReactiveFormsModule
  ]
})
export class TourForm {
  readonly tour = input<TourDto | null>(null);
  readonly save = output<SaveTourRequest>();
  readonly cancel = output<void>();

  protected readonly form = new FormGroup({
    name: new FormControl('', {
      nonNullable: true,
      validators: [Validators.required],
    }),
    distanceKm: new FormControl<number | null>(0,{
      validators: [Validators.min(1)],
    }),
  });

  constructor(){
    effect(() =>
    {
      this.form.reset({name:this.tour()?.name ?? '', distanceKm:this.tour()?.distanceKm ?? null})
    }
    )
  }

  protected submit(): void {
    const { name, distanceKm } = this.form.getRawValue();

    if (this.form.invalid || distanceKm === null || !Number.isInteger(distanceKm)) {
      this.form.markAllAsTouched();
      return;
    }

    this.save.emit({ name, distanceKm });
    this.form.reset();
  }

}
