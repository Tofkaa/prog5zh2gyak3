import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {CourseDto} from '../model/course.model';

@Injectable({
  providedIn: 'root'
})
export class CourseService {

  private readonly baseUrl = '/api/courses';

  constructor(private http: HttpClient) {
  }

  listCourses(): Observable<CourseDto[]> {
    return this.http.get<CourseDto[]>(this.baseUrl);
  }

}
