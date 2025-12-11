package day1;

public class ConditionalStatements {
	
	public static void main(String[] args) {
		
		boolean result=false;
		
		if(result) 
		{
			System.out.println("Result is true");
		}
		else
		{
			System.out.println("Result is false");
		}
		//Write a program to find the largest of 2 numbers
		int a=20,b=10;
		
		//Relational operators: >,<,>=,<=,==,!=
		
		if(a>b)
		{
			System.out.println("a is largest");
		}
		else
		{
			System.out.println("b is largest");
		}
		
		//Arithmetic operators: +,-,*,/,%
		
		int num1=50,num2=10;
		int quotient = num1/num2;//5 
		System.out.println("quotient: "+quotient);
		int remainder = num1%num2;//0
		System.out.println("remainder: "+remainder);
		
		
		
		//Write a program to find the largest of 3 numbers
		int a1=20,b1=10,c1=30;
		//Logic operators: &&, ||, !
		
		if(a1>b1 && a1>c1)
		{
			System.out.println("a1 is largest");
		}
		else if(b1>c1)
		{
			System.out.println("b1 is largest");
		}
		else
		{
			System.out.println("c1 is largest");
		}
		
		 
		//Ternary operator: ?:
		int n1=20,n2=10;
		
		String outcome	=(n1>n2)? "n1 is largett":"n2 is largest";
		System.out.println(outcome);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
