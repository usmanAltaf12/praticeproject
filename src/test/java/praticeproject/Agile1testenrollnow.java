package praticeproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import pageObjectModel.BaseObjectclass;
import pageObjectModel.CourseEnrollForm;
import pageObjectModel.HomePage;

public class Agile1testenrollnow extends BaseClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     testsetup();
      home.clickenrollnow();
      insertion.sendfname();
      insertion.sendLname();
      insertion.sendPNum();
      insertion.sendaddress();
      insertion.sendcity();
      insertion.sendpostalcode();
      insertion.sendstate();
     
      WebElement countrydropdown = driver.findElement(By.xpath("//select[@name='country']"));
      Select sel = new Select(countrydropdown);
      sel.getWrappedElement();
      sel.selectByIndex(2);
      insertion.sendemail();
      insertion.sendpass();
      insertion.sendcpass();
      insertion.sendcourse();
      Actions action = new Actions(driver);
      action.scrollToElement(driver.findElement(By.xpath("//input[@name='terms']"))).perform();
      insertion.radio();
      action.scrollToElement(driver.findElement(By.xpath("//button[@class='btn btn-primary']"))).perform();
      insertion.click();
    
   
      
	
    
    
    
      
	}

}
