public class 	SCEcomInputUtil	 {
	private static  void enterMsz()
	{
		System.out.print("           Enter the Store name   :  ");
	}
	public String readInput(){
          SCEcomInputUtil.enterMsz();
		
		StringBuffer input = new StringBuffer();
		char ch = '\u0000';
		try {
			do {
				ch = (char)System.in.read();
				input.append(ch);
			}while(ch != '\n');
		} catch(Exception e){}
		return input.toString().trim();
	}
	
	public String collectContinueChoice(){
		String input = "";
		do{
			System.out.print("Do you want to continue? (Y/N): " );
			input = readInput();
		}while(!input.equalsIgnoreCase("Y") && !input.equalsIgnoreCase("N"));
		return input;
	}
}