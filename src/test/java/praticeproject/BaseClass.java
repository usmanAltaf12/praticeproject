package praticeproject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import pageObjectModel.CourseEnrollForm;
import pageObjectModel.HomePage;

public class BaseClass {
	protected static WebDriver driver;
	protected static HomePage home;
	protected static CourseEnrollForm insertion;
	protected static Select sel;
	
	public static void testsetup() {
	 driver = new ChromeDriver();
      home = new HomePage(driver);
      
      insertion = new CourseEnrollForm(driver);
      ;
     driver.manage().window().maximize();
     driver.manage().deleteAllCookies();
     driver.get("https://www.agile1test.com");
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
     }

}
