import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import {SaveTourRequest, TourDto} from '../model/tour.model';

@Injectable({ providedIn: 'root' })
export class TourService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = '/api/tours';

  listTours(): Observable<TourDto[]> {
    return this.http.get<TourDto[]>(this.baseUrl);
  }

  create(request: SaveTourRequest): Observable<TourDto>{
    return this.http.post<TourDto>(this.baseUrl, request);
  }

  update(id:number, request: SaveTourRequest){
    return this.http.put<TourDto>(this.baseUrl+ "/"+id, request);
  }
  delete(id:number):Observable<void>{
    return this.http.delete<void>(this.baseUrl+"/"+id);
  }

}
