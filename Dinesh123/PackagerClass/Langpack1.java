//javap java.lang.Object (this command we can use for see the methods and members of class)



/*public class java.lang.Object {
  //public java.lang.Object();
  public final native java.lang.Class<?> getClass();
  public native int hashCode();
  //public boolean equals(java.lang.Object);
  protected native java.lang.Object clone() throws java.lang.CloneNotSupportedException;
  //public java.lang.String toString();
  public final native void notify();
  public final native void notifyAll();
  public final void wait() throws java.lang.InterruptedException;
  public final void wait(long) throws java.lang.InterruptedException;
  public final void wait(long, int) throws java.lang.InterruptedException;
  protected void finalize() throws java.lang.Throwable;
}*/
 class Langpack1
 {
	 public static void main(String []args)//command line promt 
	 {
		 System.out.println(args[0]);//
		 System.out.println(args[1]);
		 Langpack1 p=new Langpack1();
		 Langpack1 p1=new Langpack1();
		 
		 
		 System.out.println(p);
		System.out.println(p.toString());
		System.out.println(p.equals(p1));
		System.out.println(p.hashCode());
		//System.exit(0);
		System.out.println(p.getClass());
		Person s=new Person(22,"dinesh",'a');
		Person s1=new Person(15,"karthik",'b');
		s.getDetails();
		System.out.println(s.equals(s1));
		System.out.println(s.toString());
		//int l=System.in();
		Integer c=new Integer();		
		
		
	 }
	 
 }