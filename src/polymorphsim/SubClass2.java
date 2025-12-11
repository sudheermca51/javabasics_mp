package polymorphsim;

public class SubClass2 extends SuperClass{
	
	 public static void main(String[] args) {
		
		 SubClass2 obj = new SubClass2();
		
		 System.out.println(obj.i);
		 
		 obj.i = 10;
		 
		 System.out.println("Overriden i by 10:::"+ obj.i);
		 
		 obj.display();
		 
		 
		 // SuperClass obj1 = new SuperClass();
		 SuperClass obj1 = new SubClass2();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 obj1.display();
		 
		 
		 
	}
	 
	 
	 void display() {
			System.out.println("This is SubClass2");
		}

}
