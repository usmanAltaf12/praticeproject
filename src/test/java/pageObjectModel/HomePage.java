package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BaseObjectclass{
	private  WebDriver driver;
	private By linkenrollnowby = By.xpath("//a[@href='http://agile1test.com/pages/signUpForm.php']");
	
	
	
	
	
	
	public HomePage(WebDriver driver){
		super(driver);
	
	
		this.driver=driver;
	}
	public WebElement linkenrollnowby() {
		return driver.findElement(linkenrollnowby);
	}
	public void clickenrollnow() {
		linkenrollnowby().click();
		
		
	}

}
