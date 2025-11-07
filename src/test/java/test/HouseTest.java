package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.HouseBase;
import page.HousePage;

public class HouseTest extends HouseBase {
	
	@Test(priority=0)
	public void tittle()
	{
		String act=driver.getTitle();
		String exp="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
		Assert.assertEquals(act, exp);
	}
	
	@Test(priority=1)
	public void Logbtntest()
	{
		HousePage b = new HousePage(driver);
		b.buttonclick();
	}

}

