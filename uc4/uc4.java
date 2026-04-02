package org.example;

public class uc4 {

    public static void main(String[] args) {

        String name;

        // If arguments are provided → combine all into full name
        if (args.length > 0) {
            name = String.join(" ", args);
        } else {
            name = "World";
        }

        System.out.println("Hello, " + name + "!");
    }
}