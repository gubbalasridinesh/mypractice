public class SemicoreInputUtil2
{ 
public static void main(String[]arg)throws Exception
{
	SemicoreInputUtil1 si=new SemicoreInputUtil1();
	System.out.println("vachadu ra  "+si.readInput());
}
public String readInput() throws Exception
{  
         StringBuffer input=new StringBuffer();// char default vlaue  '\u0000'
         Character ch;//Character wrapper class
		
		do{
		   ch = Character.valueOf((char) System.in.read());
//system.in.read give byte data type so we need to typecast to char
		    input.append(ch);// we want mutable string we use string buffer or string builder
		}
		while(ch!='\n');
		return input.toString().trim();// input string buffer value we need to convert string Buffer to string we use toString method
		//trim can remove the empty spaces of before and after the word
}       
}