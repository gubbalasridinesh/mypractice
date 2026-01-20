public class Student{
	
	public static int count;
	
	private String name;
	private int age;
	private char gender;
	private int rollNo;
	private String course;
	private int marks;
	private float fee;
	static {
		System.out.println("Student class static block");
	}
	public void join(){
		count++;
		System.out.println("Student joined");
	}
	
	public static int getCount(){
		return count;
	}
	
	public void setStudentDetails(String name, int age, char gender, int rollNo, String course, int marks, float fee){
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.rollNo = rollNo;
		this.course = course;
		this.marks = marks;
		this.fee = fee;
	}
	
	public void getStudentDetails(){
		
		System.out.println("Name: " + name);
		System.out.println("Age : " + age);
		System.out.println("Gender : " + gender);
		System.out.println("Roll Number: " + rollNo);
		System.out.println("Course: " + course);
		System.out.println("Marks: " + marks);
		System.out.println("Fee: " + fee);
	}

}