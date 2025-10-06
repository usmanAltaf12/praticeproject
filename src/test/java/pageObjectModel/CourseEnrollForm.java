package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class CourseEnrollForm extends BaseObjectclass {
	private WebDriver driver;
	private By insertfname = By.xpath("//input[@id='first_name']");
	private By insertLname = By.xpath("//input[@id='last_name']");
	private By insertPNum = By.xpath("//input[@name='phone']");
	private By insertaddress= By.xpath("//input[@name='street']");
	private By insertcity= By.xpath("//input[@name='city']");
	private By insertstate= By.xpath("//input[@name='state']");
	private By selectcountry=By.xpath("//select[@name='country']");
	private By insertzip= By.xpath("//input[@name='postalCode']");
	private By insertemail= By.xpath("//input[@name ='email']");
	private By insertpass= By.xpath("//input[@name ='password']");
	private By insertcpass= By.xpath("//input[@name ='confirm_password']");
	private By selectcourse= By.xpath("//select[@id='role']");
	private By checkbox = By.xpath("//input[@name='terms']");
	private By clickenroll = By.xpath("//button[@class='btn btn-primary']");
	private By alertmsg = By.xpath("//div[@class='alert alert-warning text-center']");
	public CourseEnrollForm(WebDriver driver) {
		super(driver);
	
	
		this.driver=driver;
	}
	public WebElement insertfname() {
		return driver.findElement(insertfname);
	}
	public void sendfname() {
		insertdata(insertfname(), "Usman");
	}
	public WebElement insertLname() {
		return driver.findElement(insertLname);
	}
	public void sendLname() {
		insertdata(insertLname(), "Altaf");
	}
	public WebElement insertPNum() {
		return driver.findElement(insertPNum);
	}
	public void sendPNum() {
		insertdata(insertPNum(), "3012564274");
	}
	public WebElement insertaddress() {
		return driver.findElement(insertaddress);
	}
	public void sendaddress() {
		insertdata(insertaddress(), "152 myrtle ave");
	}
	public WebElement insertcity() {
		return driver.findElement(insertcity);
		
	}
	public void sendcity() {
		insertdata(insertcity(), "severn");
	}
	public WebElement insertstate() {
		return driver.findElement(insertstate);
	}
	public void sendstate() {
		insertdata(insertstate(), "Maryland");
	}
	public WebElement selectcountry() {
		return driver.findElement(selectcountry);
	}
	public void sendcountry() {
		selector(selectcountry(), 2);
	}
	public WebElement insertzip() {
		return driver.findElement(insertzip);
	}
	public void sendpostalcode() {
		insertdata(insertzip(), "21144");
       }
	public WebElement insertemail() {
		return driver.findElement(insertemail);
	}
	public void sendemail() {
		insertdata(insertemail(), "usmancheema0075@gmail.com");
	}
	public WebElement insertpass() {
		return driver.findElement(insertpass);
	}
	public void sendpass() {
		insertdata(insertpass(), "Usman123@");
	}
	public WebElement insertcpass() {
		return driver.findElement(insertcpass);
	}
	public void sendcpass() {
		insertdata(insertcpass(), "Usman123@");
	}
	public WebElement Selectcourse() {
		return driver.findElement(selectcourse);
		}
	public void sendcourse() {
		selector(Selectcourse(), 1);
	
	}
	public WebElement checkbox() {
		return driver.findElement(checkbox);
	}
  public void radio() {
	  checkbox().click();
  }
  public WebElement clickenroll() {
	  return driver.findElement(clickenroll);
  }
public void click() {
	clickenroll().click();
	
}

public WebElement alertmsg() {
     return driver.findElement(alertmsg);
 }
public void alertmsgby() {
	acceptalert();
}
//public WebElement cancelalert() {
//	return driver.findElement(alertmsg);
//}
public void cancel() {
	cancelalert();
}

//public String alertmsgby() {
//	return alertmsgby().getText();
	
//}
  public boolean successfully() {
	return  alertmsg().isDisplayed();
}
}



		
	
	
	
	
	

	
	
	 
	

		
	
  

	
	
	
	

