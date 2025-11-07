package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.HouseBase;

public class LoginTest extends HouseBase{
	
	@Test(priority=1)
	public void loginTest()
	{
		
		l.login("Demouserbot07@gmail.com","123123");
	}
	
	@Test(priority=2)
	public void signin()
	{
	   l.loginClick();
	   
	      String expected="https://www.houseofem5.com/account";
		  String actual= driver.getCurrentUrl();
		  Assert.assertEquals(expected, actual);
	}
	

}
