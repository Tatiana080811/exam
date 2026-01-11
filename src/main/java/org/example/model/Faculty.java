package org.example.model;

import org.example.Student;

import java.util.Set;

public class Faculty {

    private Long id;
    private String color;
    private String name;
    private Set<Student> students;

    public Faculty() {
    }


    public Faculty(String name, Long id, String color) {
        this.name = name;
        this.id = id;
        this.color = color;
    }


    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Faculty{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", color='" + color + '\'' +
                '}';
    }

}