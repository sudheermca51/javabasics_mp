package interfaceex;

public class RemoteWebDriver implements WebDriver {

	@Override
	public void get(String url) {
		System.out.println("RemoteWebDriver - navigating to: " + url);
	}

	@Override
	public void close() {
		System.out.println("RemoteWebDriver - closing the current window");
	}

	@Override
	public void quit() {
		System.out.println("RemoteWebDriver - quitting the browser");
	}

	
 
	public void navigate() {
		System.out.println("RemoteWebDriver - navigating to a new page");
	}

	@Override
	public String getTitle() {
		// TODO Auto-generated method stub
		return null;
	}
	 

}
