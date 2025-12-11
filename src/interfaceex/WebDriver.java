package interfaceex;

public interface WebDriver {

	int i=0;
	
	public static final int j = 0;
	
	
	void get(String url);
	void close();
	void quit();
	String getTitle();
	
	public abstract void click();
	
	public void clear();
	
	public static void sendKeys(String text) {
		
	}
	
}
