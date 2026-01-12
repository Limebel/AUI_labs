package got.dto.category;

import java.util.UUID;

public record CategoryEventDto(
        UUID id,
        String name
) {
}
