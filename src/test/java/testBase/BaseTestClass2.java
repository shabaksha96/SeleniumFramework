package testBase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;


public class BaseTestClass2 {
	
	
	@Test(priority =1)
	public void fgdss()
	{
		System.out.println("over");
		AssertJUnit.assertTrue(true);
	}
	
	@Test (priority =0)
	public void fgd()
	{
		System.out.println("over 345678");
		AssertJUnit.assertTrue(true);
	}
	
	

}
