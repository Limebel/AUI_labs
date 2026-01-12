package got.mapper;

import got.dto.person.PersonCollectionReadDto;
import got.dto.person.PersonCreateUpdateDto;
import got.dto.person.PersonReadDto;
import got.entity.Person;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {
    public PersonReadDto toReadDto (Person person){
        return new PersonReadDto(
                person.getId(),
                person.getName(),
                person.getAge(),
                person.getCategory().getId(),
                person.getCategory().getName()
        );
    }

    public PersonCollectionReadDto toCollectionDto(Person person) {
        return new PersonCollectionReadDto(
                person.getId(),
                person.getName()
        );
    }

    public Person toEntity(PersonCreateUpdateDto dto) {
        return Person.builder()
                .name(dto.name())
                .age(dto.age())
                .build();
    }
}
