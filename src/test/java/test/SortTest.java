

package test;

import org.testng.annotations.Test;

import base.HouseBase;

public class SortTest extends HouseBase  {
	
	@Test
	public void drop()
	{
		dr.dropdown();
	

	}
	
	@Test(priority=1)
	public void back()
	{
		dr.back();
	}
	
	@Test(priority=2)
	public void arrival()
	{
		dr.arrival();
		driver.navigate().back();
	}
	
	
	
	

}
