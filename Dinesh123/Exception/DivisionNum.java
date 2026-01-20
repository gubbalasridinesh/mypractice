public class DivisionNum
{
   private int a=11;
   private int b=0;
   int arr[]={23,43,46,7,8,9,9};
   public void divide() 
{   try
       {
        System.out.println(a);
        System.out.println(b);
		System.out.println(arr[8]);
        System.out.println(a/b);
        System.out.println(arr[4]);
       }
    catch(ArithmeticException e)
       {
	    System.out.println("division is not possible because of zero");
       }
	   catch(ArrayIndexOutOfBoundsException i)
	   {
		   System.out.println("ArrayIndexOutOfBoundsException please write in side the array");
		   System.out.println(printStackTrace());
	   }
    }
}
	 