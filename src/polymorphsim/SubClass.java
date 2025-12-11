package polymorphsim;

import java.util.Calendar;
import java.util.TimeZone;

public class SubClass extends SuperClass{
	
	 public static void main(String[] args) {
		
		  Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("EST"));
		  System.out.println(cal.getTimeInMillis());
		 
		 
		 // SuperClass obj1 = new SuperClass();
		 SuperClass obj1 = new SubClass2();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 
		 
		 
	}
	 
	 
	 void display() {
			System.out.println("This is SubClass");
		}

}
