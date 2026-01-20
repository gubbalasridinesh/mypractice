public class Throws_Demo
{
	public static void main(String ag[])
	{
		//Integer g= new Integer(33); depricated this class
		  Integer c= Integer.valueOf(44);//create and initialization of Integer wrapper class
		//c=33;
		Integer d=993;//this auto boxing 
		//Integer g="hjjijij"; string value is not taken Integer wrapper class
		System.out.println(c+" "+d+" ");
		Integer k[]={44,5,5,677,7,7};
		System.out.println(k[2]+" "+k[5]);
		//int l=Integer.ParseInt(d);
		int p=d.intValue();
		System.out.println(p);
	}
}

