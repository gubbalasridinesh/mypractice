public class StaticDemo{
	public String name = "Semicore";
	public static int x;
	static {
		System.out.println("In static block");
		System.out.println("The x value from static block: " + x);
		//System.out.println("Name : " + name);
	}
	public static void main(String[] args){
		System.out.println("In main method");
		//System.out.println("In main method - Name : " + name);
		StaticDemo sd = new StaticDemo();
		sd.x = 10;
		StaticDemo.x = 25;
		System.out.println("The x value : " + sd.x);
		System.out.println("Name - sd : " + sd.name);
	}
	
	
}