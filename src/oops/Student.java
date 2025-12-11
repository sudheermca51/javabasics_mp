package oops;

//blue print of an object
public class Student {
	//attributes or variables
	int rollNo;
	String name;
	int age;
	String course;
	
	//methods or behaviors
	public String play() {
		return "Playing cricket";
	}
	public String study() {
		return "Studying Java";
	}
	public String eat() {
		return "Eating biryani";
	}
	
	public static void main(String[] args)
	{
		System.out.println(args[0]);
		
		Student student1 = new Student();
		student1.name = "John";
		System.out.println("Student 1 details:+ Name: "+student1.name);
		
		
		Student student2 = new Student();
		student2.name="Endale";
		System.out.println("Student 2 details:+ Name: "+student2.name);
		
		 //create Student3 object
		
	}
}	
	


