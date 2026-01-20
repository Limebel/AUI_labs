import {ChangeDetectorRef, Component} from '@angular/core';
import { CategoryService } from '../category.service';
import { CommonModule } from '@angular/common';
import {FormsModule} from '@angular/forms';
import {RouterModule, Router} from '@angular/router';

@Component({
  selector: 'app-category-create',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './category-create.html',
  styleUrl: './category-create.css',
})
export class CategoryCreateComponent{
  categoryName = '';

  constructor(
    private categoryService: CategoryService,
    private router: Router
  ) {}

  onSubmit() {
    const category = { name: this.categoryName };
    this.categoryService.create(category).subscribe(() => {
      this.router.navigate(['/categories']);
    });
  }
}
