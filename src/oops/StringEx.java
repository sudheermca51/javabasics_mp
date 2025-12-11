package oops;

public class StringEx {
	
	public void test() {
		System.out.println("Test method");
	}

	public static void main(String[] args) {
		String s1 = new String();
		s1="Selenium Webdriver";
		System.out.println(s1.length());
		System.out.println(s1.codePointAt(0));
		System.out.println(s1.charAt(0));
		//Write a logic to add to add 2 strings
		String s2 = " with Java";
			System.out.println(s1+s2);
			System.out.println(s1.concat(s2));
				
			
		
		
	}
}
