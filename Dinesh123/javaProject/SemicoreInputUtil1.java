public class SemicoreInputUtil1 // calling class to get input from console
{
	public void enterMsz()
	{
		System.out.print("Enter the Store name   :  ");
	}
public String readInput()
{
	StringBuffer input=new StringBuffer();
	char ch='\u0000';
	try{
	  do{
	 ch=(char)System.in.read();
	 input.append(ch);
	   }
		 
	while(ch!='\n');
	}
	 catch(Exception e)
		  {
		  }
	return input.toString().trim();
		 
}

public 
public String CollectionContinueChoice()
{
	String input="";
	do{
		System.out.println("Do you want to continue ? (Y/N)");
		input=readInput();
	}
	while(!input.equalsIgnoreCase("Y")&&!input.equalsIgnoreCase("N"));
	return input;
	
}
}