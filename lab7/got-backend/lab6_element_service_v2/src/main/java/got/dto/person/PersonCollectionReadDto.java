package got.dto.person;

import java.util.UUID;

public record PersonCollectionReadDto (
        UUID id,
        String name
){
}
