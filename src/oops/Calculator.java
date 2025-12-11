package oops;

public class Calculator {

	int num1;
	int num2;

	public int add() {
		int c= num1+num2;
		return c;
	}
	public static void main(String[] args) {
		Calculator c1 = new Calculator();
		c1.num1=10;
		c1.num2=20;
		int result=c1.add();
		System.out.println(result);
 
		Calculator c2 = new Calculator();
		c2.num1=50;
		c2.num2=70;
		  result=c2.add();
		System.out.println(result);
	}
}