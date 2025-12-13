package day1;

public class ConditionalEx1 {

	
	public static void main(String[] args) {
		
		int num1=50,num2=30;
		
		if(num1>num2)
		{
			System.out.println("num1 is largest:::" + num1);
		}
		else
		{
			System.out.println("num2 is largest:::" + num2);
		}
		
		int num3 = num1>num2 ? num1 : num2;
		System.out.println("Largest using ternary operator:::" + num3);
		
		int a=10,b=20,c=15;
		
		 if(a>b && a>c)
		 {
			 System.out.println("a is largest:::" + a);
			 
		 }
		 else if(b>c && b>a)
		 {
			 System.out.println("b is largest:::" + b);
		 }
		 else
		 {
			 System.out.println("c is largest:::" + c);
		 }
		
	}
}
