package collections;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class SetEx {
	
	public static void main(String[] args) {
		
		 
		
		Set<String> setEX = new HashSet<String>();
		
		setEX.add("Selenium");
		setEX.add("WebDriver");
		setEX.add("Java");
		setEX.add("Selenium");
		setEX.add("Selenium");
		setEX.add("Selenium");
		setEX.remove(3);
		
		System.out.println("Size of the list: " + setEX.size());
		
		
		for (String str: setEX)
		{
			System.out.println(str);
		}
		
		
	}

}
