package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HoverPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	WebElement menu;
	
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")
	WebElement menuclick;
	
	
	public HoverPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void mouse()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOf(menu));

		Actions act=new Actions(driver);
		act.moveToElement(menu).perform();
	}
	
	public void menuclick()
	{
		menuclick.click();
	}

}
