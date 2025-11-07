package page;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	WebElement collection;
	
	@FindBy(xpath="//a[@title='Yearly Sample Subscription']")
	WebElement submenu;
	
	@FindBy(xpath="//*[@id=\"AddToCart\"]")
	WebElement addcart;
	
	@FindBy(xpath="/html/body/div[16]/div[2]/div/div[2]/div/div/div/div[2]")
	WebElement screen;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void collection() throws Exception
	{
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		act.moveToElement(collection).perform();
		
		submenu.click();
		addcart.click();
	}
	
	public void screen() throws IOException
	{
		File s=screen.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./Screenshots/cartscreenshot.png"));
		
	}
	
	

}
