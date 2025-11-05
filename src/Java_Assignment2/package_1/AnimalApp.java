
package Java_Assignment2.package_1;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class AnimalApp {
    public static void main(String[] args) {
        try {
            Cat cat1 = new Cat("Nyan cat", 4);
            Cat cat2 = new Cat("Miaou", 21);
            Dog dog1 = new Dog("Volt", 3);
            Parrot parrot1 = new Parrot("Chokobon", 2);

            cat1.speak();
            cat1.move();
            cat1.purr();
            System.out.println();
            cat2.speak();
            cat2.move();
            cat2.purr();
            System.out.println();
            dog1.speak();
            dog1.move();
            dog1.bark();
            System.out.println();
            parrot1.speak();
            parrot1.move();
            parrot1.eatFruit("Mango");

            List<Animal> animals = new ArrayList<>();
            animals.add(cat1);
            animals.add(cat2);
            animals.add(dog1);
            animals.add(parrot1);

            System.out.println("\nAnimals in list:");
            for (Animal a : animals) {
                System.out.println(" - " + a.getName() + " (age " + a.age + ")");
            }

            try (PrintWriter writer = new PrintWriter(new FileWriter("src/Java_Assignment2/package_1/OutputAnimal.txt"))) {
                for (Animal a : animals) {
                    a.writeDescription(writer);
                }
            }

            System.out.println("\nWrote descriptions to src/Java_Assignment2/package_1/OutputAnimal.txt");
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}
