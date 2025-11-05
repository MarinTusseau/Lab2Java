package Java_Assignment2.package_1;

public class Dog extends Animal {
    public Dog() {super("Anonymous Dog", 0, "Dog");}

    public Dog(String name, int age) {super(name, age, "Dog");}

    @Override
    public void move() {System.out.println(getName() + " run fast.");}

    @Override
    public void speak() {System.out.println(getName() + " says: Wouf!");}

    public void bark() {System.out.println(getName() + " barks.");}
}
