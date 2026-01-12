package got.controller;

import got.dto.event.CategoryEventDto;
import got.entity.House;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CategoryEventPublisher {
    private final RestTemplate restTemplate;

    @Value("${element-service.url}")
    private String elementServiceUrl;

    public void categoryCreated(House category) {
        CategoryEventDto dto = new CategoryEventDto(
                category.getId(),
                category.getName()
        );

        restTemplate.postForEntity(
                elementServiceUrl + "/events/categories",
                dto,
                Void.class
        );
    }

    public void categoryUpdated(House category) {
        CategoryEventDto dto = new CategoryEventDto(
                category.getId(),
                category.getName()
        );

        restTemplate.put(
                elementServiceUrl + "/events/categories/" + category.getId(),
                dto
        );
    }

    public void categoryDeleted(UUID id) {
        restTemplate.delete(
                elementServiceUrl + "/events/categories/" + id
        );
    }
}
