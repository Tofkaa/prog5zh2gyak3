import {Component, inject} from '@angular/core';
import {CommonModule} from "@angular/common";
import {CourseService} from '../../core/services/course.service';

@Component({
  selector: 'app-course-list',
  imports: [CommonModule],
  templateUrl: './course-list.component.html',
  styleUrl: './course-list.component.css',
})
export class CourseListComponent {
  private readonly courseService = inject(CourseService);
  readonly courses$ = this.courseService.listCourses();
}
