package got;

import java.io.*;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import got.entity.House;
import got.entity.Person;
import got.entity.PersonDTO;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GotAplication {
    public static void main(String[] args) {
        SpringApplication.run(GotAplication.class, args);

/*
        //Task2
        House stark = new House("Stark");
        House lannister = new House("Lannister");
        House baratheon = new House("Baratheon");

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

        stark.addMember(jon);
        stark.addMember(sansa);
        lannister.addMember(tywin);
        baratheon.addMember(myrcella);

        // add all houses to a collection
        List<House> houses = new ArrayList<>();
        houses.add(stark);
        houses.add(lannister);
        houses.add(baratheon);

        print_categories(houses);

        //Task3
        Set<Person> allPeople = houses.stream()
                .flatMap(house -> house.getMembers().stream())
                .collect(Collectors.toSet());

        System.out.println();
        System.out.println("All people:");
        allPeople.forEach(System.out::println);

        //Task4
        System.out.println();
        System.out.println("Children sorted by name:");
        allPeople.stream()
                .filter(person -> person.getAge() < 18)
                .sorted(Comparator.comparing(Person::getName))
                .forEach(System.out::println);

        //task5
        System.out.println();
        System.out.println("DTO People:");
        List<PersonDTO> dtoPeople = allPeople.stream()
                .map(person -> PersonDTO.builder()
                        .name(person.getName())
                        .age(person.getAge())
                        .houseName(person.getHouse().getName())
                        .build()
                )
                .sorted()
                .toList();

        dtoPeople.forEach(System.out::println);

        //taks6
        System.out.println();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("houses.dat"))) {
            oos.writeObject(houses);
            System.out.println("Houses saved to file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("File save failed.");
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("houses.dat"))) {
            List<House> loadedHouses = (List<House>) ois.readObject();
            print_categories(loadedHouses);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        //task7
        System.out.println();
        System.out.println("Parallel procesing:");
        parallelProcessing(houses);
    }

    public static void print_categories(List<House> categories) {
        categories.forEach(category -> {
            System.out.println(category);
            category.getMembers().forEach(person -> {
                System.out.println("   - " + person);
            });
        });
    }

    public static void parallelProcessing(List<House> houses) {

        ForkJoinPool pool = new ForkJoinPool(3);

        try {
            pool.submit(() ->
                    houses.parallelStream().forEach(house -> {
                        try {
                            System.out.println(
                                    Thread.currentThread().getName() +
                                            " processing house: " + house.getName()
                            );

                            Thread.sleep(2000);

                            house.getMembers().forEach(person -> {
                                System.out.println(
                                        "   " + Thread.currentThread().getName() +
                                                " → " + person
                                );
                            });
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    })
            ).get();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            pool.shutdown();
            try {
                pool.awaitTermination(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
            }
        }
*/
    }
}