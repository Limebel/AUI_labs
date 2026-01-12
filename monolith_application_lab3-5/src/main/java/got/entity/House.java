package got.entity;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import lombok.*;
import jakarta.persistence.*;

@NoArgsConstructor(force = true,access = AccessLevel.PUBLIC)
@Entity
@Table(name = "houses")
@Getter @Setter
@EqualsAndHashCode(of = "id")
@RequiredArgsConstructor
public class House implements Comparable<House>, Serializable {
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
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @OneToMany(
            mappedBy = "house",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Person> members = new HashSet<>();

    public void addMember(Person member) {
        members.add(member);
        member.setHouse(this);
    }
    public void removeMember(Person member) {
        members.remove(member);
        member.setHouse(null);
    }

    @Override
    public int compareTo(House o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return String.format("House: %s", name);
    }

    public void printWithId() {
        System.out.println(name + " (ID: " + id + ")");
    }
}
