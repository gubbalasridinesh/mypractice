import java.util.ArrayList;

public class ArrayListDemo{
	
	public static void main(String[] args){
		ArrayList al1 = new ArrayList();
		
		System.out.println("al1 size : " + al1.size());
		System.out.println("al1 isEmpty : " + al1.isEmpty());
		
		al1.add("Ravi");
		al1.add("Kiran");
		al1.add("Pavan");
		al1.add("Gagan");
		al1.add("Ramu");
		al1.add("Ramesh");
		System.out.println("al1 size : " + al1.size());
		System.out.println("al1 isEmpty : " + al1.isEmpty());
		
		al1.add(Integer.valueOf(101));
		al1.add(Float.valueOf(101));
		al1.add(Long.parseLong("18545678"));
		Employee emp1 = new Employee();
		emp1.setEmpId(Integer.parseInt("1001"));
		emp1.setName("Kalyan");
		emp1.setSalary(Float.valueOf("85000.00"));
		al1.add(emp1);
		al1.add(new Employee());
		al1.add(new Employee());
		al1.add(6, new Employee());
		al1.set(8, new Employee());
		al1.addFirst(987); // auto-boxing : primitive type value storing into wraper class object
		int x = Integer.valueOf(98); // auto-unboxing: extracting primitive value from wraper class object
		al1.addLast(987);
		
		System.out.println("al1 size : " + al1.size());
		System.out.println("al1 isEmpty : " + al1.isEmpty());
		
		al1.remove(3);
		System.out.println("al1 size after removal of index3 element: " + al1.size());
		al1.removeFirst();
		System.out.println("al1 size after removal of first element: " + al1.size());
		al1.removeLast();
		System.out.println("al1 size after removal of last element: " + al1.size());
		al1.remove("Ramu");
		System.out.println("al1 size after removal of Ramu element: " + al1.size());
		
		ArrayList al2 = new ArrayList();
		al2.add("Gagan");
		al2.add("Pavan");
		System.out.println("al2 size : " + al2.size());
		System.out.println("al2 isEmpty : " + al2.isEmpty());
		
		al1.removeAll(al2);
		System.out.println("al1 size after removal of al2 elements: " + al1.size());
		
		ArrayList al3 = new ArrayList(10);
		System.out.println("al3 size : " + al3.size());
		System.out.println("al3 isEmpty : " + al3.isEmpty());
		
		al3.addAll(al1);
		System.out.println("al3 size after adding of al1 elements: " + al3.size());
		al3.addAll(4, al2);
		System.out.println("al3 size after adding of al2 elements: " + al3.size());
		
		System.out.println("Ramesh is present in the al3? : " + al3.contains("Ramesh"));
		System.out.println("all of al2 element are present in the al3? : " + al3.containsAll(al2));
		
		System.out.println("Retaining all elements from al2 in al3 : " + al3.retainAll(al2));
		System.out.println("al3 size after retainig all of al2 elements: " + al3.size());
		
	}
	
}






	