package got.controller;

import got.dto.person.PersonCollectionReadDto;
import got.dto.person.PersonCreateUpdateDto;
import got.dto.person.PersonReadDto;
import got.entity.CategoryRef;
import got.entity.Person;
import got.exception.NotFoundException;
import got.mapper.PersonMapper;
import got.service.CategoryRefService;
import got.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService personService;
    private final CategoryRefService categoryService;
    private final PersonMapper personMapper;

    @PostMapping("/categories/{categoryId}/people")
    public ResponseEntity<PersonReadDto> createPerson(
            @PathVariable UUID categoryId,
            @RequestBody PersonCreateUpdateDto dto
    ) {
        CategoryRef category = categoryService.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not known in Element service"));

        Person personEntity = personMapper.toEntity(dto);
        personEntity.setCategory(category);
        Person savedPerson = personService.save(personEntity);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(personMapper.toReadDto(savedPerson));
    }

    @GetMapping("/people")
    public List<PersonCollectionReadDto> getAllPeople() {
        return personService.findAll()
                .stream()
                .map(personMapper::toCollectionDto)
                .toList();
    }

    @GetMapping("/people/{id}")
    public ResponseEntity<PersonReadDto> getPerson(@PathVariable UUID id) {
        return personService.findById(id)
                .map(personMapper::toReadDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NotFoundException("Person not found"));
    }

    @GetMapping("/categories/{categoryId}/people")
    public List<PersonCollectionReadDto> getPeopleByCategory(@PathVariable UUID categoryId) {
        CategoryRef category = categoryService.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not known in Element service"));

        return personService.findByCategoryId(categoryId)
                .stream()
                .map(personMapper::toCollectionDto)
                .toList();
    }

    @PutMapping("/people/{id}")
    public ResponseEntity<PersonReadDto> updatePerson(
            @PathVariable UUID id,
            @RequestBody PersonCreateUpdateDto dto
    ) {
        Person existingPerson = personService.findById(id)
                .orElseThrow(() -> new NotFoundException("Person not found with id: " + id));
        existingPerson.setName(dto.name());
        existingPerson.setAge(dto.age());

        Person updatedPerson = personService.save(existingPerson);
        return ResponseEntity.ok(personMapper.toReadDto(updatedPerson));
    }

    @DeleteMapping("/people/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable UUID id) {
        boolean deleted = personService.deleteById(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            throw new NotFoundException("Person not found with id: " + id);
        }
    }
}
