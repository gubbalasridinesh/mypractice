public class ThreadDemo extends Thread
{
	public static void main(String [] args)
	{
		ThreadDemo t1=new ThreadDemo();
	
		
		System.out.println(Thread.MIN_PRIORITY);
		System.out.println(Thread.NORM_PRIORITY);
		System.out.println(Thread.MAX_PRIORITY);
	//System.out.println(Thread.interruptLock);
	
	t1.king();
	}
	public void king()	
		{
			for(int i=1;i<=20;i++)
			{
				if(i==0)
				{
				System.err.print("* ");
				}
					System.out.print("++");
		
			}
		}
}
