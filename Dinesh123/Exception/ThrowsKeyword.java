 public class ThrowsKeyword
 {
	 public void practice()throws Exception
	 {
		 int k=333;
		 int f=12;
		 System.out.println(f/0+" jiojiojj");
	 }
	 public static void main(String []args) throws Exception
	 {
		 System.out.println(" Throws key working has to do");
		 ThrowsKeyword tat=new ThrowsKeyword();
		
try{		tat.practice();
		 		 System.out.println(" Throws key working has to do");

	tat.practice();}
		 catch(Exception e){
			 System.out.println(e.getMessage());
		 }
	 }
		 
 }