package got.entity;

import java.io.Serializable;

import lombok.*;

@Setter @Getter
@EqualsAndHashCode
@Builder
@AllArgsConstructor
public class PersonDTO implements Comparable<PersonDTO>, Serializable {
    private final String name;
    private final int age;
    private final String houseName;

    @Override
    public int compareTo(PersonDTO o) {
        if (this.name.compareTo(o.name) != 0) {
            return this.name.compareTo(o.name);
        }
        else return Integer.compare(this.age, o.age);
    }

    @Override
    public String toString() {
        return String.format("Person: %s, age: %d, from house: %s", name, age, houseName);
    }
}
