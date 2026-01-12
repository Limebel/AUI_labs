package got.repository;

import got.entity.CategoryRef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoryRefRepository extends JpaRepository<CategoryRef, UUID>{

    Optional<CategoryRef> findByName(String name);
}
