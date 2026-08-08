package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {


		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		String actualtitle = driver.getTitle();
		String expectedtitle = "Google";
		
		System.out.println("Actual title = "+actualtitle);
		
		if(actualtitle.equals(expectedtitle))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		driver.close();

	}

}
