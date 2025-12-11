package collections;

public class StringArray {

	
	public Object[] languageList() {
		
		Object[] strArray = new Object[4];//size of array is 4
		strArray[0] = "Selenium";
		strArray[1] = "WebDriver";
		strArray[2] = "Java";
		strArray[3] = 10.25;
		
		Object o1 = new String();
		Object o2 = new Integer(10);
		Object o3 = new Double(10.25);
		Object o4 = new Character('c');
		
		
		return strArray;
		
	}
	public static void main(String[] args) {
		
		StringArray obj = new StringArray();
		 Object[] languages = obj.languageList();
		
		//accessing the values from array
		System.out.println("First Language: " + ((String) languages[0]).length());//index 0
		System.out.println("Second Language: " + languages[1]);//index 1
		System.out.println("Third Language: " + languages[2]);//index 2
		System.out.println("Third Language: " + ((String) languages[3]).length());//index 2
		
		 
	}
}
