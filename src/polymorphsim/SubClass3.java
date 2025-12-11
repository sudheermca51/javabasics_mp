package polymorphsim;

public class SubClass3 extends SuperClass{
	
	 public static void main(String[] args) {
		
		 SubClass3 obj = new SubClass3();
		
		 System.out.println(obj.i);
		 
		 obj.i = 10;
		 
		 System.out.println("Overriden i by 10:::"+ obj.i);
		 
		 obj.display();
		 
		 
		 // SuperClass obj1 = new SuperClass();
		 SuperClass obj1 = new SubClass3();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 
		 
		 
	}
	 
	 
	 void display() {
			System.out.println("This is SubClass3");
		}

}
