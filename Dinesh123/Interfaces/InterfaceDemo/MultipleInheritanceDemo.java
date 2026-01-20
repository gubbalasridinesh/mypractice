public class MultipleInheritanceDemo{
	public static void main(String args[]){
		Flyer fl1 = new SuperMan(); // implicite typecasting - widening
		fl1.fly();
		Talker tk1 = (Talker)fl1; //Explicitie type Casting
		tk1.talk();
		Flyer fl2 = new Eagle();
		fl2.fly();
		//f12.method1();
		Person p1 = new Person();
		//SuperMan sm4 = (SuperMan)p1;
		Person p = new SuperMan();
		p.talk();
		//p.fly(); // error
		SuperMan sm3 = (SuperMan)p; // explicite typecasting - narrowing - downcasting
		sm3.fly();
		
		Parrot pr = new Parrot();
		pr.talk();
		pr.fly();
		pr.method1();
		Talker tk3 = pr;
		tk3.method1();
		Flyer fl3 = pr;
		fl3.method1();
		
		SuperMan sm1 = new SuperMan();
		sm1.talk();
		sm1.fly();
		
		//Talker tk1 = new SuperMan();
		tk1.talk();
		//tk1.fly();
		
		int x = 25;
		long l = x; // implicite typecasting 
		
		//int y = l; // it is error can not store larger datatype value into small datatype variable
		int y = (int)l; // explicite typecasting - widening
		//boolean ch = (boolean) x; // it is error due to incompatible types
		
		char ch = 'A';
		int z = ch;
		char ch1 = (char)z;
	}
}









