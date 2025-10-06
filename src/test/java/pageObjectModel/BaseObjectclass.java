package pageObjectModel;

import java.sql.Driver;
import java.sql.DriverAction;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class BaseObjectclass {
	protected static Select sel;
	protected static Actions action;
	private WebDriver driver;
	protected static WebDriverWait wait;
	protected static Alert alert;

	
	public BaseObjectclass(WebDriver driver) {
	    
		this.driver=driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
	}
	

	
	
	
	
	public void insertdata(WebElement e, String data) {
		
		e.clear();
		wait.until(ExpectedConditions.visibilityOf(e));
		
		e.sendKeys(data);
	}
	   public void selector(WebElement e, int index) {
		   sel=new Select(e);
		   sel.selectByIndex(index);
	   }
	   public void action(WebElement e) {
			action= new Actions(driver);
			action.moveToElement(e);
		}
	  public void acceptalert() {
		  alert=driver.switchTo().alert();
		  alert.accept();
		  alert.getText();
	  }
	  public void cancelalert() {
		 alert=driver.switchTo().alert();
			  alert.dismiss();
	 }
	  public void assertvisibility(boolean condition) {
		  if(condition) {
			  System.out.println("pass");
		  }else {
			  System.out.println("fail");
		  }
		
	  }
		   
	   

 }

	
	

	


