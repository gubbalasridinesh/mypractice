public class AskUser
{
 private static String readInput;
 public static void main(String[]args) throws Exception
 {
	 int ch=System.in.read();
	readInput = String.valueOf((char) ch);
 AskUser as=new AskUser();
 System.out.println(as.collectContinueChoice());
 }
public String collectContinueChoice(){
		String input = "";
		do{
			System.out.print("Do you want to continue? (Y/N): " );
			input = readInput;
		}while(!input.equalsIgnoreCase("Y") && !input.equalsIgnoreCase("N"));
		return input;
	}
}