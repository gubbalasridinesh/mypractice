public class Parrot implements Talker, Flyer {
	
	@Override
	public void talk(){
		System.out.println("Parrot is talking");
	}
	
	@Override
	public void fly(){
		System.out.println("Parrot is flying");
	}
	
	@Override
	public void method1(){
		System.out.println("Method1");
	}
	
	/* not allowed this scenarios
	@Override
	public int method1(){
		System.out.println("Method1");
		return 8;
	}
	
	@Override
	public String method1(){
		System.out.println("Flyer Method1");
		return "Hello";
	}*/
}