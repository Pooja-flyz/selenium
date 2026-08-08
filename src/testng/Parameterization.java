package testng;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterization {
	
	@Parameters({"v"})
	@Test
	public void test1(String v)
	{
		System.out.println("value :"+ v);
	}

}
