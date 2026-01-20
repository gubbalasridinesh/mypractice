public class ThrowsExample
{
  public void maina() throws Exception
  {
	  System.out.println(10/0);
  }
  public void mainb()
  {
	  
	  System.out.println(44/8);
  }
  public static void main(String[]args)throws Exception
  {
	  System.out.println("main method");
	  ThrowsExample te1=new ThrowsExample();
	  try{
	  te1.maina();
	  }
	  catch(Exception e)
	  { System.out.println(e.toString()+" "+e.getMessage()+" "+" "+e.getCause()+" "+e.getStackTrace());// these are exception inbuilt methods
	  }
	  te1.mainb();
  }
  
}