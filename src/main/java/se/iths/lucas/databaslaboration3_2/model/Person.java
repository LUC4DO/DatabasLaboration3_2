package se.iths.lucas.databaslaboration3_2.model;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer id;

    private String firstName;
    private String lastName;
    private Double income;
    private LocalDate dob;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Task> tasks = new ArrayList<>();

    // JPA behöver en tom konstruktör
    protected Person() {
    }

    // Konstruktör
    public Person(String firstName, String lastName, Double income, LocalDate dob) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.income = income;
        this.dob = dob;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getDob() {
        return dob;
    }

    // Getter för att få fältet task
    public List<Task> getTasks() {
        return tasks;
    }

    @Override
    public String toString() {
        return "Person{id=%d, namn=%s %s, inkomst=%.2f, född=%s}"
                .formatted(id, firstName, lastName, income, dob);
    }

    public void addTask(Task task) {
        tasks.add(task);
        task.setPerson(this);
    }
}
