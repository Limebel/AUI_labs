package got.dto.house;

import java.util.Set;
import java.util.UUID;

public record HouseReadDto (
        UUID id,
        String name
){
}
