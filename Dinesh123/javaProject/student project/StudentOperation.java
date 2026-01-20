import java.util.HashSet;
import java.util.Set;
import java.util.Scanner;
public class StudentOperation
{
	
	private Set<Student> store=new HashSet<>();
	
public void addStudent()
{
	Scanner sc=new Scanner(System.in);
	Student student=new Student();
	System.out.print("Enter the roll number  : ");
	student.setStudentRollNo(sc.nextLong() );
	System.out.print("Enter the roll name    : ");
	student.setStudentName(sc.next());
	System.out.print("Enter the roll branch  : ");
	student.setStudentBranch(sc.next() );
	System.out.print("Enter the roll section : ");
	student.setStudentSection(sc.next().charAt(0));
	System.out.print("Enter the roll DOB     : ");
	student.setStudentDOB(sc.next());
	System.err.println("=================================================");
	store.add(student);
}

public void showStudent()
{
	for (Student student: store) 
	{
     System.err.println("student roll number   : "+student.getStudentRollNo());
	 System.err.println("student name          : "+student.getStudentName());
	 System.err.println("student Branch        : "+student.getStudentBranch());
	 System.err.println("student section       : "+student.getStudentSection());
	 System.err.println("student date of birth : "+student.getStudentDOB());
	 System.err.println("=================================================");
     }
}
public void showStudentById()
{
}
	

}