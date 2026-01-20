public class StaticKeyWord
{
	static int a=10;
	static{
		System.out.println("static block is execute before main method  fnifjifj");
	}
public static void main(String[]args)
{ 
System.out.println("xqxwd");

StaticKeyWord skw=new StaticKeyWord();
         skw.main1();
		 StaticKeyWord.main2();// we can call the static method with class name
		 skw.main2();//we can the static method with object variable 
		 
}
public void main1()
{
	System.out.println("main1 method "+StaticKeyWord.a+"we call the static variable with class name ");
	System.out.println("main1 method ");
}
public static void main2()
{
	System.out.println("static keyword in method" +"we can call the method without object creation");
	System.out.println("nnjin");
}
}