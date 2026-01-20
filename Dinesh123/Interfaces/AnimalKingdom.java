class AnimalKingdom
{
	public static void main(String[] args)
	{
		Animal a1=new Dog();//loose coupling
		a1.eat();
		a1.sleep();//common method 
		Cat c1=new Dog();//loose coupling
		c1.shout();
		c1.run();
		//c1.sleep();//common method but different return type not possible case in interface
		System.out.println(Dog.ST_CAT);// call the variable by implement class name 
		
        System.out.println(Cat.ST_CAT);//call the variable by interface
	}
}

