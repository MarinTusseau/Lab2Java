package Java_Assignment2.package_1;

public class Parrot extends Animal{
    public Parrot() {
        super("Anonymous Parrot", 0, "Parrot");
    }

    public Parrot(String name, int age) {
        super(name, age, "Parrot");
    }

    @Override
    public void move() {
        System.out.println(getName() + "Flaps its wings and hops from branch to branch.");
    }

    @Override
    public void speak() {
        System.out.println(getName() + " says: Cuiiii !");
    }

    public void eatFruit(String fruit) {
        System.out.println(getName() + " pecks at a " + fruit + ".");
    }
}
