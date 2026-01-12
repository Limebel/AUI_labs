package got.controller;

import got.dto.category.CategoryEventDto;
import got.entity.CategoryRef;
import got.exception.NotFoundException;
import got.service.CategoryRefService;
import got.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/events/categories")
@RequiredArgsConstructor
public class CategoryEventController {
    private final CategoryRefService categoryRefService;
    private final PersonService personService;

    @PostMapping
    public ResponseEntity<Void> onCategoryCreated(
            @RequestBody CategoryEventDto dto
    ) {
        CategoryRef category = new CategoryRef(dto.id(), dto.name());
        categoryRefService.save(category);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateCategory(
            //@PathVariable UUID id,
            @RequestBody CategoryEventDto dto
    ) {
        CategoryRef category = categoryRefService.findById(dto.id())
                .orElseThrow(() -> new NotFoundException("Category not known in Element service with id: " + dto.id()));
        category.setName(dto.name());

        categoryRefService.save(category);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> onCategoryDeleted(
            @PathVariable UUID id
    ) {
        categoryRefService.deleteById(id);
        personService.deleteByCategoryId(id);
        return ResponseEntity.noContent().build();
    }
}
