package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SortPage {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[2]/main/div[4]/div/div/div/div[2]/div/div[2]/div/div/div[1]/div/button/span")
	WebElement dropdown;
	
	@FindBy(xpath="/html/body/div[2]/main/div[4]/div/div/div/div[2]/div/div[2]/div/div/div[1]/div/ul/li[3]/button")
	WebElement dropclick;
	
	@FindBy(xpath="//div[contains(@class,'boost-sd__product-image-wrapper--natural')]//a[contains(@aria-label,'Flora Perfume Roll-On')]")
	WebElement arrivalclick;
	
	@FindBy(xpath="//body/div/main[contains(@role,'main')]/div/div/div/div/div/div/div/div/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/button[1]")
	WebElement cart;
	
	public SortPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void dropdown()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement drop = wait.until(ExpectedConditions.visibilityOf(dropdown));
		dropdown.click();
		dropclick.click(); 
	}
	
	public void back()
	{
		driver.navigate().back();
	}
	
	public void arrival()
	{
		Actions act=new Actions(driver);
		act.moveToElement(arrivalclick).perform();
		cart.click();
	}

}
