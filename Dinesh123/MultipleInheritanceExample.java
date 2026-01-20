// Main class
public class MultipleInheritanceExample {
    public static void main(String[] args) {
        Dog d = new Dog();

        // Inherited from LivingBeing
        d.breathe();

        // Inherited from Mammal
        d.walk();

        // From interfaces
        d.eat();
        d.play();

        // Own method
        d.bark();
    }
}