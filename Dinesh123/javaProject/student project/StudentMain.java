public class StudentMain
{
  public static void main(String []args)
	{
		
		StudentOperation operation=new StudentOperation();
		
		for(int i=0;i<3;i++)
		{
	    operation.addStudent();
		}
		
		operation.showStudent();
        operation.showStudentById();
	}

}
