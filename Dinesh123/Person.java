public class Person
    {
       private String name;
	   private int age;
	   private String gender;
	   Person(String name, int age, String gender)
	   {
		   this.name = name;
		   this.age = age;
		   this.gender = gender;
	   }
	   Person(String name)
	   {
		   this.name = name;
	   }
	   Person(int age)
	   {
		   this.age = age;
	   }
	   
	   Person(String name,int age)
	   {
		   this.name = name;
		   this.age = age;
	   }
	   Person(int age, String gender)
	   {
		   this.age = age;
		   this.gender = gender;
	   }
	   Person(String name,String gender)
	   {
		   this.name = name;
		   this.gender = gender;
	   }
	   public void SetAge()
	   {
	       age = age;
	   }
	   public int getAge()
	   {
		   return age;
	   }
	  
	   
    }