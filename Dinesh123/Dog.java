// Class that extends a class and implements multiple interfaces
class Dog extends Mammal implements Animal, Pet {
    @Override
    public void eat() {
        System.out.println("Dog eats bones.");
    }

    @Override
    public void play() {
        System.out.println("Dog plays fetch.");
    }

    void bark() {
        System.out.println("Dog barks loudly.");
    }
}