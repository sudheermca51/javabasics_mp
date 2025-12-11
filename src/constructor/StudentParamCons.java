package constructor;

import java.io.File;

public class StudentParamCons {
	
	int i=0;
	String greetMessage;
	
	void play()
	{
		System.out.println("Student is playing");
		
	}

	//default constructor
	StudentParamCons()
	{
		
		greetMessage="Good Morning";
	}
	//parameterized constructor
	StudentParamCons(String studentName)
	{
		
		greetMessage="Good Morning "+studentName;
	}
	
	public static void main(String[] args) {
		
		File f = new File("MyFile.txt");  //parameterized constructor
		
		String s11 = new String();// default constructor
		
		String s12 = new String("Vibhor");// parameterized constructor
		
		
		
		StudentParamCons s = new StudentParamCons();
		StudentParamCons s1 = new StudentParamCons();
		StudentParamCons s2 = new StudentParamCons();
		
		System.out.println(s.greetMessage);
		System.out.println(s1.greetMessage);
		System.out.println(s2.greetMessage);
		
		
		StudentParamCons s3 = new StudentParamCons("Vibhor");
		System.out.println(s3.greetMessage);
	}
}
