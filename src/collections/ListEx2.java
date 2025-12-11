package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ListEx2 {
	
	public static void main(String[] args) {
		
		//add() - add elements to the list
		//get(index)-get the value from the list
		//size()-size of the list
		
		//SuperClass is able to hold the object of SubClass
		//Interface List is able to hold the object of class implementing that interface
		
		//WebDriver driver = new ChromeDriver();
		
		List<String> alistEx = new ArrayList<String>();
		
		alistEx.add("Sauce Labs Backpack");
		alistEx.add("Sauce Labs Bike Light");
		alistEx.add("Sauce Labs Bolt T-Shirt");
		alistEx.add("Sauce Labs Fleece Jacket");
		alistEx.add("Sauce Labs Onesie");
		alistEx.add("Test.allTheThings() T-Shirt (Red)");
	
		Collections.reverse(alistEx);
		
		System.out.println("Size of the list: " + alistEx.size());
		
		
		for(int i=0;i<alistEx.size();i++) 
		{
			System.out.println("Language " + (i+1) + ": " + alistEx.get(i));
		}
		
		
	}

}
