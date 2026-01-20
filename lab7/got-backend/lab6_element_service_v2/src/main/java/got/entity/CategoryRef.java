package got.entity;
import java.util.UUID;

import lombok.*;
import jakarta.persistence.*;

@NoArgsConstructor(force = true,access = AccessLevel.PROTECTED)
@Entity
@Table(name = "categories")
@Getter @Setter
@EqualsAndHashCode(of = "id")
@AllArgsConstructor
@RequiredArgsConstructor
public class CategoryRef {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @NonNull
    @Column(name = "name", nullable = false, unique = true)
    private String name;


    @Override
    public String toString() {
        return String.format("Category: %s", name);
    }

    public void printWithId() {
        System.out.println(name + " (ID: " + id + ")");
    }
}
