 public class Village 
 {
	 public static void main(String[] args)
	 {
		Person p1 = new Person("Dinesh",25,"male");
		Person p2 =  new Person("Karthik");
		       p2 = new Person(21,"male");
		Person p3 = new Person("Markendeya");
		       p3 = new Person(54,"male");
		Person p4 = new Person("latha",50,"female");
		Person p5 = new Person("Divya",30,"female");
		System.out.println("the hightest age of the persons is = "+
		personAgevalid(p1.getAge(),p2.getAge(),p3.getAge(),p4.getAge(),p5.getAge()));
		
		Person arr[]=new Person[];
	 }
    public static int personAgevalid(int age1, int age2,int age3, int age4, int age5)
	 {
		   
		int high_age = (age1>age2&&age1>age3&&age1>age4&&age1>age5?age1:age2>age3&&age2>age4
		                 &&age2>age5?age2:age3>age4&&age3>age5?age3:age4>age5?age4:age5);
					 
			return high_age;
	 }			  
 }