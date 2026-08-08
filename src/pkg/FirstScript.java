package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {

	public static void main(String[] args) {
		
		//Chromedriver();
		//edgedriver();
		//firefoxdriver();
		
		
		ChromeDriver driver = new ChromeDriver();//to open chrome
		driver.get("https://www.google.com");//to load appli
		driver.quit();//to cancel entire browser
		driver.close();//to close a tab
	}

}
