package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"CustomerEmail\"]")
	WebElement lemail;
	
	@FindBy(xpath="//*[@id=\"CustomerPassword\"]")
	WebElement lpass;
	
	@FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement signin;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login(String email,String Pass)
	{
		lemail.sendKeys(email);
		lpass.sendKeys(Pass);
		
	}
	
	public void loginClick()
	{
		signin.click();
		
		  
		   
	}
	

}
