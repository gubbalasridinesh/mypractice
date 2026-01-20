public class ThrowExample
{
public static void main(String[]args)
{
   	System.out.println("main start");
		ThrowExample te=new ThrowExample();
	     try{
		 te.main1();
		 }
		 catch(Exception r)
		 { 
		 System.out.println("jhhuh"+r.getMessage());	
		 }
		te.main3();
}
public void main1() 
{
	int a=9;
	int b=0;
	if(b==0){
		throw new GooException("you are good");
	
	}
	else{
		System.out.println(a/b);
	}
	
}
public static void main3()
{
	System.out.println("after dangerous statement i will run or not");
}
}