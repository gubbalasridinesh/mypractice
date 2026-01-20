public class ThrowKeyword  // throws keyword basic program for customize excetion this program have
                           // blind syntax to goo
{
	public void learn(int age )// throws Exception
	{ 
	
	if (age<=18)
	{
        throw new LoveException("he is pilla bacha");
		//System.out.println("lnfnehfej" );
	}
	
	else
	{
		System.out.println("he is big bacha");
	}
	
		
	}
public static void main(String []args) //throws Exception
{
	System.out.println("tis id start");
	ThrowKeyword ke=new ThrowKeyword();
	try{
		ke.learn(12);
	}
	catch(LoveException e)
	{ 
	System.out.println("vsvsgvegveg" +e.getMessage());
	}
}
}