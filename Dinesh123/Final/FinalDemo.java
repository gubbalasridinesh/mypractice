public class FinalDemo{
	public static void main(String[] args){
		
		System.out.println("Count value :: " + Demo.count);
		
		Demo d = new Demo(25);
		d.showCount();
		SubClass subc = new SubClass();
		subc.showValue();
		//d.setValue(36);
		d.showValue();
		
		d.showCount();
		Demo d1 = new Demo(25);
		d1.showCount();
		d.showCount();
		d1.count = 8;
		
		d.showCount();
		System.out.println("Count value :: " + Demo.count);
	}
}