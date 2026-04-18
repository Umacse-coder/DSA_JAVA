class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void makeSound() {
        System.out.println("Animal makes a sound");
    }

    void display() {
        System.out.println("Animal name: " + name);
    }
}

class Dog extends Animal {

    Dog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " barks");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {

        Dog d = new Dog("Buddy");

        d.display();
        d.makeSound();
    }
}