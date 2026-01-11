package org.example;

import org.example.model.AgeRegistrationExeption;

public class Main {
    public static void main(String[] args) {
        try {
            org.example.Student youngSrudent = new org.example.Student("Дэвид", "Грей", 14);

            System.out.println(youngSrudent.toString());
        } catch (AgeRegistrationExeption ex) {
            System.err.println(ex.getMessage());
        }
    }

}