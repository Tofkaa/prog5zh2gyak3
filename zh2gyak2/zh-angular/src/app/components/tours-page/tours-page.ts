import {Component, inject, signal} from '@angular/core';
import {TourService} from '../../core/services/tour.service';
import {SaveTourRequest, TourDto} from '../../core/model/tour.model';
import {TourForm} from '../tour-form/tour-form';
import {TourList} from '../tour-list/tour-list';

@Component({
  selector: 'app-tours-page',
  templateUrl: './tours-page.html',
  imports: [
    TourForm,
    TourList
  ]
})
export class ToursPage {
    private readonly tourService = inject(TourService);
    protected readonly tours = signal<TourDto[] | null>(null);
    protected readonly selected = signal<TourDto | null>(null);

    ngOnInit(): void {
      this.load();
    }

    protected save(request: SaveTourRequest){
      const selected = this.selected();
      if(selected){
        this.tourService.update(selected.id, request).subscribe(()=>this.reload());
      } else {
        this.tourService.create(request).subscribe(()=>this.reload());
      }
    }

  protected remove(tour:TourDto):void {
    if(!confirm('Delete tour?')){
      return
    }
    this.tourService.delete(tour.id).subscribe(
      {
        next:()=> this.reload()
      }
    )
  }

    protected reload(){
      this.selected.set(null);
      this.load();
    }

    private load(): void {
      this.tourService.listTours().subscribe(tours => this.tours.set(tours));
    }
}
