package got.init;

import got.entity.CategoryRef;
import got.entity.Person;
import got.service.CategoryRefService;
import got.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner{
    private final CategoryRefService houseService;
    private final PersonService personService;

    @Override
    public void run(String... args) {
        /*Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("This is a GOT Application. Type 'help' to see available commands");

        while (running) {
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "help":
                    printHelp();
                    break;

                case "listcat":
                    listHouses();
                    break;

                case "listcatw/elem":
                    listHousesWithMembers();
                    break;

                case "listelem":
                    listPeople();
                    break;

                case "addcat":
                    addHouse(scanner);
                    break;

                case "addelem":
                    addPerson(scanner);
                    break;

                case "deletecat":
                    deleteHouse(scanner);
                    break;

                case "deleteelem":
                    deletePerson(scanner);
                    break;

                case "exit":
                    running = false;
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Unknown command. Type 'help' to see available commands.");
            }
        }
    }

    private void printHelp() {
        System.out.println("Available commands:");
        System.out.println("help          - List available commands");
        System.out.println("listcat       - List all Got Houses in database");
        System.out.println("listcatw/elem - List all Got Houses with their Members");
        System.out.println("listelem      - List all People in database");
        System.out.println("addcat        - Add a new Got House");
        System.out.println("addelem       - Add a new Person");
        System.out.println("deletecat     - Delete an existing Person");
        System.out.println("deleteelem    - Delete an existing Person");
        System.out.println("exit          - Stop the application");
    }

    private void listHouses () {
        System.out.println("All houses:");
        List<CategoryRef> houses = houseService.findAll();
        houses.forEach(house -> {
            System.out.println(house);
        });
    }

    private void listHousesWithMembers() {
        System.out.println("All houses:");
        List<CategoryRef> houses = houseService.findAllWithMembers();
        houses.forEach(house -> {
            System.out.println(house);
            house.getMembers().forEach(person -> {
                System.out.println("   - " + person);
            });
        });
    }

    private void listPeople() {
        List<Person> people = personService.findAllWithCategory();
        people.forEach(person -> {
            System.out.println(person);
        });
    }

    private void addHouse(Scanner scanner) {
        System.out.print("Enter house name: ");
        String name = scanner.nextLine();

        CategoryRef house = new CategoryRef(name);

        houseService.save(house);
        System.out.println("House added: " + house.getName());
    }

    private void addPerson(Scanner scanner) {
        System.out.print("Enter person name: ");
        String name = scanner.nextLine();

        System.out.print("Enter person age: ");
        int age;
        try{
            age = Integer.parseInt(scanner.nextLine());
        }catch (NumberFormatException e){
            System.err.println("Invalid input - age must be an integer");
            return;
        }

        listHouses();
        System.out.print("Enter House Name for this person: ");
        String houseName = scanner.nextLine();

        CategoryRef house = houseService.findByName(houseName);
        if (house == null) {
            System.out.println("House not found. Cancelling add operation.");
            return;
        }

        personService.createPerson(name, age, house);
        System.out.println("Person added: " + name);
    }

    private void deleteHouse(Scanner scanner) {
        System.out.print("All houses: ");
        List<CategoryRef> houses = houseService.findAll();
        houses.forEach(CategoryRef::printWithId);
        System.out.print("Enter House ID to delete. Be careful this may also delete House Members: ");
        UUID houseId;
        try {
            houseId = UUID.fromString(scanner.nextLine());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid UUID format. Operation cancelled.");
            return;
        }

        if (houseService.deleteById(houseId)) {
            System.out.println("House deleted: " + houseId);
        }
        else {
            System.out.println("House not found: " + houseId);
        }
    }

    private void deletePerson(Scanner scanner) {
        System.out.println("All people:");
        List<Person> people = personService.findAllWithCategory();
        people.forEach(Person::printWithId);
        System.out.print("Enter Person ID to delete: ");
        UUID personId;
        try {
            personId = UUID.fromString(scanner.nextLine());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid UUID format. Operation cancelled.");
            return;
        }

        if (personService.deleteById(personId)) {
            System.out.println("Person deleted: " + personId);
        }
        else {
            System.out.println("Person not found: " + personId);
        }*/
    }


        /*House stark = new House("Stark");
        House lannister = new House("Lannister");
        House baratheon = new House("Baratheon");

        houseService.save(stark);
        houseService.save(lannister);
        houseService.save(baratheon);

        Person jon = Person.builder()
                .name("Snow Jon")
                .age(16)
                .build();
        stark.addMember(jon);

        Person sansa = Person.builder()
                .name("Stark Sansa")
                .age(14)
                .build();
        stark.addMember(sansa);

        Person tywin = Person.builder()
                .name("Lannister Tywin")
                .age(58)
                .build();
        lannister.addMember(tywin);

        Person myrcella = Person.builder()
                .name("Baratheon Myrcella")
                .age(10)
                .build();
        baratheon.addMember(myrcella);

        personService.save(jon);
        personService.save(sansa);
        personService.save(tywin);
        personService.save(myrcella);*/
}
