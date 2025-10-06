package praticeproject;

import org.testng.annotations.Test;

import pageObjectModel.CourseEnrollForm;
import pageObjectModel.HomePage;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v136.fedcm.model.Account;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

public class NewTestNg extends BaseClass {



  @Test
	      
	 public  void f() {
	  //test body 
	 
	 home.clickenrollnow();
	 insertion.sendfname();
	 insertion.sendLname();
	 insertion.sendPNum();
     insertion.sendaddress();
     insertion.sendcity();
     insertion.sendpostalcode();
     insertion.sendstate();
     insertion.sendcountry();
     insertion.sendemail();
     insertion.sendpass();
     insertion.sendcpass();
     insertion.sendcourse();
     Actions action = new Actions(driver);
     action.scrollToElement(driver.findElement(By.xpath("//input[@name='terms']"))).perform();
     insertion.radio();
     action.scrollToElement(driver.findElement(By.xpath("//button[@class='btn btn-primary']"))).perform();
     insertion.click();
   
     insertion.cancel();
//     insertion.cancel();
   
   
     // String actualalert = driver.getTitle();
 	  //String expectedalert= "An account with this email already exists. Please login here or use a different email to register.";
     // Assert.assertEquals(actualalert, expectedalert);
  
	 
	  
	  
	  
	 
	
	
	  
	  
  }
  @BeforeMethod
  public void beforeMethod() {
	  
		
			 
  }

  @AfterMethod
  public void afterMethod() {
	
  
  }

  @BeforeTest
  public void beforeTest() {
	  testsetup();
	   
	    
  }

  @AfterTest
  public void afterTest() {
	 driver.close();
  }

}
