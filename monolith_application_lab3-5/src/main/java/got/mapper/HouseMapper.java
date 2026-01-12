package got.mapper;

import got.dto.house.HouseCollectionReadDto;
import got.dto.house.HouseCreateUpdateDto;
import got.dto.house.HouseReadDto;
import got.dto.person.PersonCollectionReadDto;
import got.entity.House;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class HouseMapper {
    private final PersonMapper personMapper;

    public HouseMapper(PersonMapper personMapper) {
        this.personMapper = personMapper;
    }

    public HouseReadDto toReadDto (House house){
        return new HouseReadDto(
                house.getId(),
                house.getName(),
                house.getMembers()
                        .stream()
                        .map(personMapper::toCollectionDto)
                        .collect(Collectors.toSet())
        );
    }

    public HouseCollectionReadDto toCollectionDto(House house) {
        return new HouseCollectionReadDto(
                house.getId(),
                house.getName()
        );
    }

    public House toEntity(HouseCreateUpdateDto dto) {
        House house = new House();
        house.setName(dto.name());
        return house;
    }
}
