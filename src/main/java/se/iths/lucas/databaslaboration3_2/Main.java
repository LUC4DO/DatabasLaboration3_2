package se.iths.lucas.databaslaboration3_2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.lucas.databaslaboration3_2.model.Person;
import se.iths.lucas.databaslaboration3_2.model.Task;
import se.iths.lucas.databaslaboration3_2.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final PersonRepository personRepository;

    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {

        boolean exit = false;
        while (!exit) {
            switch (IO.readln("""
                    
                    Please enter an option:
                    1: Create a new person
                    2: Add Task to person
                    3: Show one person
                    4: Show all persons
                    5: Delete a person
                    0: Exit application
                    """)) {
                case "0" -> exit = true;
                case "1" -> createPerson();
                case "2" -> addTaskToPerson();
                case "3" -> showOnePerson();
                case "4" -> showAllPersons();
                case "5" -> deletePerson();
                default -> IO.println("Wrong input, Try again\n");
            }
        }
    }

    public void createPerson() {
        String firstName = IO.readln("Please enter firstname:\n");
        String lastName = IO.readln("Please enter lastname:\n");
        Double income = Double.valueOf(IO.readln("Please enter income:\n"));
        LocalDate dob = LocalDate.parse(IO.readln("Please enter date of birth:\n"));

        // Sparar person objektet till databasen
        personRepository.save(new Person(firstName, lastName, income, dob));
        IO.println("\nPerson has been saved");
    }

    public void addTaskToPerson() {
        Optional<Person> personOptional = personRepository.findById(Integer.valueOf(IO.readln("Please enter the persons id:\n")));
        if (personOptional.isEmpty()) {
            IO.println("\nNot a valid Id");
        } else {
            Person person = personOptional.get();
            person.addTask(new Task(IO.readln("Please enter the title:\n")));
            personRepository.save(person);
            IO.println("\nThe Task has successfully been saved");
        }
    }

    public void showOnePerson() {
        Optional<Person> personOptional = personRepository.findById(Integer.valueOf(IO.readln("Please enter Id:\n")));
        if (personOptional.isEmpty()) {
            IO.println("\nNot a valid Id");
            return;
        }
        Person person = personOptional.get();
        IO.println(person);

        if (person.getTasks().isEmpty()) {
            IO.println("\nMissing task information");
        } else {
            for (Task task : person.getTasks()) {
                IO.println("Task: " + task.getTitle());
            }
        }
    }

    public void showAllPersons() {
        List<Person> personList = personRepository.findAll();
        for (Person person : personList) {
            IO.println(person);
        }
    }

    public void deletePerson() {
        Optional<Person> personOptional = personRepository.findById(Integer.valueOf(IO.readln("\nPlease enter ID:\n")));
        if (personOptional.isEmpty()) {
            IO.println("\nThis Id does not exist");
        } else {
            personRepository.delete(personOptional.get());
            IO.println("\nThis entry has now been deleted");
        }
    }
}
