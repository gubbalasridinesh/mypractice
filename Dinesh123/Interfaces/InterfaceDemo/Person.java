
public class Person implements Talker{
	private String name;
	private int age;
	private char gender;
	
	public void setDetails(String n, int a, char g){
		name = n;
		age = a;
		gender = g;
	}
	
	public void getDetails(){
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Gender : " + gender);
	}
	
	@Override
	public void talk(){
		System.out.println("Person is talking");
	}
}