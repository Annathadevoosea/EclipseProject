package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page.HomePage;
import page.HoverPage;
import page.LoginPage;
import page.SortPage;

public class HouseBase {
	
	public static WebDriver driver;
	public LoginPage l;
	public HoverPage hp;
	public SortPage dr;
	public HomePage ad;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.houseofem5.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void mthd()
	{
		l=new LoginPage(driver);
		hp=new HoverPage(driver);
		dr=new SortPage(driver);
		ad=new HomePage(driver);
	}

}
