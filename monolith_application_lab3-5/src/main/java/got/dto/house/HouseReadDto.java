package got.dto.house;

import java.util.Set;
import got.dto.person.PersonCollectionReadDto;
import java.util.UUID;

public record HouseReadDto (
        UUID id,
        String name,
        Set<PersonCollectionReadDto> members
){
}
