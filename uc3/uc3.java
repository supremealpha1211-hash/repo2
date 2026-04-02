package org.example;

public class uc3 {

    public static void main(String[] args) {

        String name;

        // Use argument if provided, otherwise default to "World"
        if (args.length > 0) {
            name = args[0];
        } else {
            name = "World";
        }

        System.out.println("Hello, " + name + "!");
    }
}