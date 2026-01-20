class MainAnimal
{
public static void main(String[]args)
{
Animal a=new Dog();//parentclass rf= new child class() constructor
//a.bark();
a.eat();
Dog d=new Dog();
d.bark();
d.eat();
Animal a1=new Animal();
a1.eat();
Dog d1 = (Dog) a;//childclass rf=(childclass) parent rf
d1.eat();
d1.bark();
}
}