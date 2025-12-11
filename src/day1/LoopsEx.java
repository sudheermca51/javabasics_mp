package day1;

public class LoopsEx {

	public static void main(String[] args) throws InterruptedException {


		
		
		
		String s =new String("Selenium");		
		char ch = s.charAt(0);
		System.out.println("The character at 0th position is: " + ch);
		
		boolean result =s.equals("Selenium");
		System.out.println("The result of equals method is: " + result);
		
		
		
		
		
		
		
		
		/*
		 * for(initialization; condition; increment/decrement)
		 */
		for(int i=0; i<10;i++)
		{
			System.out.println("Hello World! " + i);
		}
		System.out.println("********************************");
		for(int i=10; i>0;i--)
		{
			System.out.println("Hello World! " + i);
		}

		String expected="Hello World!";

		String actual="";
		 

		while(!(actual.equals(expected)))
		{
			for(int i=0;i<5;i++)
			{

				Thread.sleep(2000); //wait for 2 seconds
				actual="Hello World!";//read from the wesbite
				System.out.println("Actual is equals to expected? " + actual.equals(expected));
				if(actual.equals(expected))
				{
					System.out.println("Expected text is matched");
					break;
				}
			}

		}
	}
}
