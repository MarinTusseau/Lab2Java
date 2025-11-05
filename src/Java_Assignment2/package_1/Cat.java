package Java_Assignment2.package_1;

public class Cat extends Animal {
    public Cat() {
        super("Anonymous Cat", 0, "Cat");
    }

    public Cat(String name, int age) {
        super(name, age, "Cat");
    }

    @Override
    public void move() {
        System.out.println(getName() + " walks 1 paw after the other.");
    }

    @Override
    public void speak() {
        System.out.println(getName() + " says: Meow!");
    }

    public void purr() {
        System.out.println(getName() + " purrs.");
    }
}
