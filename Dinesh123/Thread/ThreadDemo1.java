public class ThreadDemo1 extends Thread
{
  public static void main(String[] args)
  {
     System.out.println("ffdgg");
	 ThreadDemo1 g=new ThreadDemo1();
	 ThreadDemo1 g1=new ThreadDemo1();
	 ThreadDemo1 g2=new ThreadDemo1();
	 ThreadDemo1 g3=new ThreadDemo1();
	 ThreadDemo1 g4=new ThreadDemo1();
	 g.start();
	  g1.start();
	   g2.start();
	    g3.start();
		 g4.start();
		 try{
		 g.join();
		 g1.join();
		 g2.join();	
		 g3.join();
		 g4.join();
		 }
		 catch(Exception e)
		 {
			 System.out.println("ghuihuh");
		 }
	 g.queen(1);
	 g1.queen(2);
	 g2.queen(3);
	 g3.queen(4);
	 g4.queen(5);
  }
  public void queen(int d)
  {
	  for(int i = 1; i <= 5; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(d);
				try{
				Thread.sleep(1000);
				}
				catch(Exception e)
				{
					System.out.println("ddd");
				}
            }
            System.out.println();
        }
  }
}