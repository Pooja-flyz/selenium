package testng;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileUploadRobot {

	ChromeDriver driver;
	@BeforeClass
	public void setup()
	
	{
		driver = new ChromeDriver();
		System.out.println("Browser opened");
		
	}
	
	@BeforeMethod
	public void guru99()
	{
		driver.get("https://demo.guru99.com/test/upload/");	 
	}
	
	@Test
	public void fileupload() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		fileupload("C:\\Users\\pooja\\OneDrive\\Documents\\Pooja_DOC\\paintings\\MY PAINTINGS\\paint7.png");
	}
	
	public void fileupload (String s) throws AWTException
	{
		StringSelection strselection = new StringSelection(s);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strselection, null);

		
		Robot robo = new Robot();
		
	robo.delay(3000);
	
	//Presses and holds down the Ctrl key.
		robo.keyPress(KeyEvent.VK_CONTROL);
		
		/*Presses the V key while Ctrl is held.
		Together, this performs Ctrl + V, which pastes the file path from the clipboard into the file upload dialog.*/
		robo.keyPress(KeyEvent.VK_V);
		
		//Releases the V key.
		robo.keyRelease(KeyEvent.VK_V);
		
//		Releases the Ctrl key.
//		At this point, the paste operation is complete.
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		
		//Presses the Enter key.
//		This confirms the selected file in the Windows file chooser.
		robo.keyPress(KeyEvent.VK_ENTER);
		
//		Releases the Enter key.
		robo.keyRelease(KeyEvent.VK_ENTER);
	}
}
