public class ThreadDemo
{
 public static void main(String []args)
 {
    ThreadDemo td=new ThreadDemo();
	td.plus(8);
	td.gang(8);
  }
 
 public void plus(int m)
 {
	 int k=m;
  for(int i=1;i<=k;i++)
  {
   for(int j=1;j<=i;j++)
   { System.out.print("++ ");
   }
   System.out.println();
   
  }
	 
 }
 public void gang(int m)
 {
	 int k=m;
  for(int i=1;i<=k;i++)
  {
   for(int j=1;j<=i;j++)
   { System.out.print("$ ");
   }
   System.out.println();
   
  }
	 
 }
}