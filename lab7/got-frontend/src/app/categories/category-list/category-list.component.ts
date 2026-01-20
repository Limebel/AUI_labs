import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CategoryService } from '../category.service';
import { Category } from '../category.model'
import { CommonModule } from '@angular/common';
import {Router, RouterModule} from '@angular/router';

@Component({
  selector: 'app-category-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './category-list.component.html',
  styleUrl: './category-list.component.css',
})
export class CategoryListComponent implements OnInit {
  categories: Category[] = [];

  constructor(private categoryService: CategoryService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.loadCategories();
  }

  loadCategories(): void {
    this.categoryService.getAll().subscribe({
      next: (data) => {
        if (Array.isArray(data)) {
          this.categories = data;
        }
        else if ((data as any).content) {
          this.categories = (data as any).content;
        }
        else
        {
          this.categories = data;
        }
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('error:', err);
      }
    });
  }

  deleteCategory(id: string): void {
    this.categoryService.delete(id).subscribe(() => {
      this.categories = this.categories.filter(c => c.id !== id);
    });
  }
}
