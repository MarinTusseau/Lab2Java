package Java_Assignment2.package_1;

import java.io.PrintWriter;

public abstract class Animal {
    private String name;
    public int age;
    protected String species;

    public Animal() {
        this.name = "Unknown";
        this.age = 0;
        this.species = "Unknown";
    }

    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }

    public void speak() {
        System.out.println(name + " makes a sound.");
    }

    public String getName() {
        return name;
    }

    public abstract void move();

    public void writeDescription(PrintWriter writer) {
        writer.println("Animal:");
        writer.println("  name: " + name);
        writer.println("  age: " + age);
        writer.println("  species: " + species);
    }
}