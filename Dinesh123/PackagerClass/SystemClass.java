public class SystemClass{
	public static void main(String []args)
	{
		String name="dinesh";
		System.out.println(name +" "+name.hashCode());
		name="ganesh";
        System.out.println(name +" "+name.hashCode()+" "+name.getClass());
        String num=new String();
		String sec=new String("A grade");
		
        num="twentttwo";
        System.out.println(num);		
		System.out.println(sec+" "+sec.length());
		System.out.println(num.charAt(0));
		System.out.println(num.equals(sec));		
		String num1=new String("twentTtwo");
		System.out.println(num.equalsIgnoreCase(num1));
		
	}
}