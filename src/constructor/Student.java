package constructor;

public class Student {
	
	
	int i=0;
	String schoolName;
	
	void play()
	{
		System.out.println("Student is playing");
		
	}
	//default constructor
	Student()
	{
		this.schoolName="XYZ School";//this is used to refer current class instance variable
		System.out.println("this variable:"+ this);
		System.out.println("in constructor");
	}

	public static void main(String[] args) {
		
		Student s = new Student();//Step2 a implicit call to constructor its available
								  //Step2 a explicit call to constructor not available
		System.out.println("s object"+ s);
		System.out.println(s.schoolName);
		
		
		Student s1 = new Student();
		System.out.println(s1.schoolName);
		
		
	}
}
