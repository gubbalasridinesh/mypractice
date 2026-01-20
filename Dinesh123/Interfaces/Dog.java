class Dog implements Animal,Cat//mutiple inheritance possible with interface

{
	public void eat()
	{
		System.out.println("Dog are eating meat");
	}
	public void shout()
	{
		System.out.println("cat are shouting");
	}
	public void run()
	{ 
	    System.out.println("cat are running");
	}
	public void sleep()
	{
		System.out.println("Dog are sleep on floor");
	}
	

}	