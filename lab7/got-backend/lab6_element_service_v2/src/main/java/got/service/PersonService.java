package got.service;

import got.entity.CategoryRef;
import got.entity.Person;
import got.repository.PersonRepository;
//import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository personRepository;

    public Person save(Person person) {
        return personRepository.save(person);
    }

    public Optional<Person> findById(UUID id) {
        return personRepository.findById(id);
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

/*    @Transactional(readOnly = true)
    public List<Person> findAllWithCategory() {
        List<Person> people = personRepository.findAll();
        people.forEach(p -> p.getCategory().getName()); // initialize house
        return people;
    }*/

    public List<Person> findByCategory(CategoryRef category) {
        return personRepository.findByCategory(category);
    }

    public List<Person> findByCategoryId(UUID categoryId) {
        return personRepository.findByCategoryId(categoryId);
    }

    @Transactional
    public void delete(Person person) {
        personRepository.delete(person);
    }

    @Transactional
    public boolean deleteById(UUID id) {
        Optional<Person> personOpt = findById(id);

        if (personOpt.isPresent()) {
            delete(personOpt.get());
            return true;
        }
        return false;
    }

    @Transactional
    public void deleteByCategoryId(UUID categoryId) {
        personRepository.deleteByCategoryId(categoryId);
    }

/*    @Transactional
    public void createPerson(String name, Integer age, CategoryRef house) {
        Person person = Person.builder()
                .name(name)
                .age(age)
                .house(house)
                .build();
        //house.addMember(person);
        save(person);
    }*/
}
