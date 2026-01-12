package got.entity;

import java.io.Serializable;
import java.util.UUID;

import lombok.*;
import jakarta.persistence.*;

@Entity
@Table(name = "people")
@NoArgsConstructor(force = true,access = AccessLevel.PROTECTED)
@Getter
@Setter
@EqualsAndHashCode(of = {"name", "age"})
@Builder
@AllArgsConstructor
public class Person implements Comparable<Person>, Serializable {
    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = UUID.randomUUID();
        }
    }

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @NonNull
    @Column(name = "name", nullable = false)
    private String name;

    @NonNull
    @Column(name = "age", nullable = false)
    private int age;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryRef category;

    @Override
    public int compareTo(Person o) {
        if (this.name.compareTo(o.name) != 0) {
            return this.name.compareTo(o.name);
        }
        else return Integer.compare(this.age, o.age);
    }

    @Override
    public String toString() {
        return String.format("Person: %s, age: %d, from category: %s", name, age, category.getName());
    }

    public void printWithId() {
        System.out.println(name + " from category " + category.getName() + " (ID: " + id + ")");
    }
}




