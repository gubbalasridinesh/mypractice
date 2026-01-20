public class SEMICEcomInputUtil
{
	
     public static void main(String[]args)   // my modification code for testing
     {
	  SEMICEcomInputUtil sc=new SEMICEcomInputUtil();// total variables use is StringBuilder not String
	    StringBuilder k=sc.readInput();
		System.out.println("this is out put  "+k);
      }
    public StringBuilder readInput()
      {
    StringBuilder input=new StringBuilder();
	 Character ch;
	  try{
	        do{
	           ch=(char)System.in.read();//read methods gives output in bytes only we need to type cast change to charector
		       input.append(ch);//append is do concatination operation 
	          }
	     while(ch!='\n');// condition loop is rotated upto press enter button
		 
	     }
      catch(Exception e)//we can write catch method without statements
	  {
		 
	  }
	  return input;
	  }
}