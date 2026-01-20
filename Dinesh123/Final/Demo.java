public class Demo{
	final int x = 67;
	public static int count;
	/*public void setValue(int x){
		this.x = x;
	}*/
	public Demo(){
		count = count + 1;
		System.out.println("x is initialized");
		System.out.println("x value : " + x);
	}
	public Demo(int x){
		count ++;
		//this.x = x;
		System.out.println("Parameterized constructor");
	}
	public final void showValue(){
		System.out.println("x value :: " + x);
	}
	public void showCount(){
		System.out.println("Count :: " + count);
	}
}