package test;

import org.testng.annotations.Test;

import base.HouseBase;

public class HoverTest extends HouseBase{
	
	
	@Test(priority=1)
	public void menutest()
	{
		hp.mouse();
	}
	
	@Test(priority=2)
	public void menuclicktest()
	{
		hp.menuclick();
	}

}
