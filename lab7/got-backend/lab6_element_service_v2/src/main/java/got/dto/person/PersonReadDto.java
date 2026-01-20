package got.dto.person;

import java.util.Set;
import java.util.UUID;

public record PersonReadDto (
        UUID id,
        String name,
        int age,
        UUID houseId,
        String housename
){
}
