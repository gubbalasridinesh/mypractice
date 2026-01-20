public class SuperMan extends Person implements Talker, Flyer{
	@Override
	public void fly(){
		System.out.println("Superman is flying");
	}
	
	@Override
	public void talk(){
		System.out.println("Superman is Talking");
	}
}