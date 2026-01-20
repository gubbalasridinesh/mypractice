public class StringBufferExample
{
public static void main(String[]args)
{
	StringBufferExample ss=new StringBufferExample();
	ss.main1();
}
public void main1()
{
	StringBuffer sb =new StringBuffer("king");
	System.out.println(sb+" "+sb.hashCode());
	sb.append("dom");
	System.out.println(sb);
	System.out.println(sb.hashCode());
}
}