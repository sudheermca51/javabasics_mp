package day1;

import java.util.Scanner;

public class LoopsEx1 {

	public static void main(String[] args) {
		
//		for(intialization;condition;increment/decrement)
//		{
//			//body
//		}
		//Execute the body 11 times (0 to 10)
		
		for(int i=0;i<=10;i++)
		{
				System.out.println("Hello, World!" + i);
		}
		//Execute the body till the condition is true
		
		int num1=0;
		Scanner sc=new Scanner(System.in);
		int boundary=sc.nextInt();
		
		System.out.println("**********Using while loop**********");
		while(num1<=boundary)
		{
			System.out.println("Hello, World!" + num1);
			num1++;
		}
		
		int a=10,b=20;
		
		boolean result = (a!=b)?true:false;
		
		System.out.println("result: "+result);
		
	}
}











