package got.controller;

import got.dto.house.HouseCollectionReadDto;
import got.dto.house.HouseCreateUpdateDto;
import got.dto.house.HouseReadDto;
import got.entity.House;
import got.exception.NotFoundException;
import got.mapper.HouseMapper;
import got.service.HouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/houses")
@RequiredArgsConstructor
public class HouseController {
    private final HouseService houseService;
    private final HouseMapper houseMapper;

    @PostMapping
    public ResponseEntity<HouseReadDto> createHouse(
            @RequestBody HouseCreateUpdateDto dto
    ) {
        House houseEntity = houseMapper.toEntity(dto);
        House savedHouse = houseService.save(houseEntity);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(houseMapper.toReadDto(savedHouse));
    }

    @GetMapping
    public List<HouseCollectionReadDto> getAllHouses() {
        return houseService.findAll()
                .stream()
                .map(houseMapper::toCollectionDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HouseReadDto> getHouse(@PathVariable UUID id) {
        return houseService.findById(id)
                .map(houseMapper::toReadDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NotFoundException("House not found with id: " + id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HouseReadDto> updateHouse(
            @PathVariable UUID id,
            @RequestBody HouseCreateUpdateDto dto
    ) {
        House existingHouse = houseService.findById(id)
                .orElseThrow(() -> new NotFoundException("House not found with id: " + id));
        existingHouse.setName(dto.name());

        House updatedHouse = houseService.save(existingHouse);
        return ResponseEntity.ok(houseMapper.toReadDto(updatedHouse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHouse(@PathVariable UUID id) {
        boolean deleted = houseService.deleteById(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            throw new NotFoundException("House not found with id: " + id);
        }
    }
}
