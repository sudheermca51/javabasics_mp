package interfaceex;

public class ChromeDriver extends RemoteWebDriver {
	
	int i ; 
	
	public void click() {
		System.out.println("ChromeDriver - clicking on an element");
	}
	
	public void sendKeys(String text) {
		System.out.println("ChromeDriver - typing text: " + text);
	}
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://example.com");
		driver.close();
 
		
	}

}
