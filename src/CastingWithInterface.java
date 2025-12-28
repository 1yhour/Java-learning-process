// Interface defining a contract for making sound
interface SoundMaker {
    void makeSound(); // Abstract method (no body)
}

// Abstract class providing some common behavior
abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    // Concrete method (shared by all animals)
    public void eat() {
        System.out.println(name + " is eating.");
    }

    // Abstract method (to be implemented by subclasses)
    abstract void move();
}

// Dog class: Extends Animal and implements SoundMaker
class Dog extends Animal implements SoundMaker {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void move() {
        System.out.println("Dog is running on four legs.");
    }

    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

// Bird class: Extends Animal and implements SoundMaker
class Bird extends Animal implements SoundMaker {
    public Bird(String name) {
        super(name);
    }

    @Override
    public void move() {
        System.out.println("Bird is flying in the sky.");
    }

    @Override
    public void makeSound() {
        System.out.println("Chirp! Chirp!");
    }
}

// Main class to test the setup
public class CastingWithInterface {
    public static void main(String[] args) {
        Animal dog = new Dog("Max");
        Animal bird = new Bird("Tweety");

        // Using abstraction: Treat them as Animals
        dog.eat();
        dog.move();
        ((SoundMaker) dog).makeSound(); // Cast to access interface method
       //dog is an Animal reference pointing to a Dog object
       //The cast (SoundMaker) checks if the object dog points to can be treated as a SoundMaker. Since Dog implements SoundMaker, this succeeds.
        bird.eat();
        bird.move();
        ((SoundMaker) bird).makeSound();
    }
}

/*
((SoundMaker) dog).makeSound(); uses casting to access an interface method not available through the Animal reference type.
It works because the actual object (Dog) implements SoundMaker, and Java verifies this at runtime.
Casting is a way to “unlock” additional functionality when working with polymorphic references.
 */