class Person extends Exception
{
	private int rollNo;
	private String name;
	private char grade;
	Person(int rollNo,String name, char grade)
	{
		this.rollNo=rollNo;
		this.name=name;
		this.grade=grade;
	}
	public void getDetails()
	{
		System.out.println("Rollno of student : "+rollNo );
		System.out.println("name of the student : "+name);
		System.out.println("Grade of the student : "+grade);
	}
	@Override
	public boolean equals(Object obj)
	{
		Person l=(Person) obj;
		 if(!this.name.equals(l.name))
		{
			return false;
		}
		else if(this.grade !=l.grade)
		{
			return false;
		}
		else if(this.rollNo!=l.rollNo)
		{
			return false;
		}
		else
		return true;
	}
	@Override
	public String toString()
	{
		String str=" ";
		str=" { "+" name : "+name+" rollno : "+rollNo+"  grade : "+ grade+" }";
		return str;
	}
	
}