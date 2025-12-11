package inheritance;

public class Car extends Vehicle {

	public void engine()	{
		System.out.println("Car Engine");
	}
	
	
	public static void main(String args[])	{
		Car c1 = new Car();//Step#2 
		c1.engine();//sub class method	//Step#3
		c1.steering();//super class method
		c1.hashCode();
	}

}
