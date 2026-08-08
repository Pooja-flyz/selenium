package test_pkg;

import java.awt.AWTException;

import org.testng.annotations.Test;

import base_pkg.KPLoginBaseClass;

public class KPAddProprtyTest extends KPLoginBaseClass 
{

	@Test(priority = 3)
	public void test() throws InterruptedException, AWTException

	{
		ap.addpropertyclick();
		ap.setvalues("villa","kochi","villa for sale");
	}
	
}
