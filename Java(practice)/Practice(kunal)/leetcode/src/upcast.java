class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    @Override
    void eat() {
        System.out.println("Dog is eating");
    }

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class upcast {
    public static void main(String[] args) {
        // Upcasting: Dog object to Animal reference
        Animal animal = new Dog();

        // Call methods on the Animal reference
        animal.eat();  // Calls the overridden eat() method in Dog
        // animal.bark(); // This line would cause a compilation error

        // Downcasting: Animal reference to Dog object
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.bark();  // Now we can call bark() method
        }
    }
}
