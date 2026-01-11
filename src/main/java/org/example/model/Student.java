package org.example;

import org.example.model.AgeRegistrationExeption;
import org.example.model.Faculty;

import java.util.Objects;

public class Student {

    private Long id;
    private String firstName;
    private String lastName;
    private int age;

    private Faculty faculty;

    private static final int MIN_AGE_FOR_REGISTRATION = 16;

    public Student() {}

    public Student(String firstName, String lastName, int age) throws AgeRegistrationExeption {
        if (age < MIN_AGE_FOR_REGISTRATION) {
            throw new AgeRegistrationExeption("Студент слишком молод для зачисления. Минимальный возраст 16 лет");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age &&
                Objects.equals(id, student.id) &&
                Objects.equals(firstName, student.firstName) &&
                Objects.equals(lastName, student.lastName) &&
                Objects.equals(faculty, student.faculty);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, age, faculty);
    }
}