package got.repository;

import got.entity.Person;
import got.entity.CategoryRef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PersonRepository extends JpaRepository<Person, UUID>{

    List<Person> findByCategory(CategoryRef house);

    void deleteByCategoryId(UUID categoryId);

    List<Person> findByCategoryId(UUID categoryId);
}
