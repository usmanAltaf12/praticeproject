package pageObjectModel;

import java.sql.Driver;
import java.sql.DriverAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
 
public class BaseObjectclass {
	protected static Select sel;
	
	
	
	
	public void insertdata(WebElement e, String data) {
		e.clear();
		e.sendKeys(data);
	}
	   public void selector(WebElement e, int index) {
		   sel=new Select(e);
		   sel.selectByIndex(index);
	   }
	  
		   
	   

 }

	
	

	


