package test;

import org.testng.annotations.Test;

import base.HouseBase;

public class HomeTest extends HouseBase {
	
	@Test(priority=0)
	public void add() throws Exception
	{
		ad.collection();
		
	}
	
	@Test(priority=1)
	public void screenshot() throws Exception
	{
		ad.screen();
	}

}
