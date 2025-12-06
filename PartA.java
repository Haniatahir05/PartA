class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    void fetch() {
        System.out.println("Dog is fetching the ball");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }

    void scratch() {
        System.out.println("Cat is scratching");
    }
}

public class PartA {
    public static void main(String[] args) {

        System.out.println("-- Testing Child Class Objects --");
        Dog d1 = new Dog();
        d1.sound();
        d1.fetch();

        Cat c1 = new Cat();
        c1.sound();
        c1.scratch();
        System.out.println("\n-- Upcasting Example --");
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();
        a2.sound();
     
        System.out.println("\n-- Safe Downcasting --");
        Animal obj1 = new Dog();
        Dog safeDog = (Dog) obj1;
        safeDog.fetch();

        System.out.println("\n-- Unsafe Downcasting (Will Crash) --");
        Animal x = new Cat();
        Dog wrong = (Dog) x;
        wrong.fetch();
    }
}
