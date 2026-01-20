public class Institute{
	
	public static void main(String args[]){
		System.out.println("In main method");
		System.out.println("Students Count :: " + Student.count);
		System.out.println("Students Count :: " + Student.getCount());
		Student st1 = new Student();
		Student st2 = new Student();
		Student st3 = new Student();
		Student st4 = new Student();
		Student st5 = new Student();
		Student st6 = new Student();
		Student st7 = new Student();
		Student st8 = new Student();
		Student st9 = new Student();
		Student st10 = null;
		
		st1.join();
		st9.join();
		st2.join();
		
		System.out.println("Students Count :: " + Student.count);
		System.out.println("Students Count :: " + Student.getCount());
		System.out.println("Students Count from st9:: " + st9.count);
		System.out.println("Students Count from st1:: " + st1.count);
		System.out.println("Students Count from st10:: " + st10.getCount());
		
		
		
	}
	
}