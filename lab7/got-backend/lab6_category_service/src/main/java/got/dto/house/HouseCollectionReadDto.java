package got.dto.house;

import java.util.UUID;

public record HouseCollectionReadDto(
        UUID id,
        String name
){
}
