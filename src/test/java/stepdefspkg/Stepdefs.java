package stepdefspkg;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import praticeproject.BaseClass;

public class Stepdefs  extends BaseClass{
	@Given("user in the courseenrollment form")
	public void user_in_the_courseenrollment_form() {
		testsetup();
		home.clickenrollnow();
	}
	    

	@When("user insert fname")
	public void user_insert_fname() {
		insertion.sendfname();
	}

	@When("user insert lname")
	public void user_insert_lname() {
	   insertion.sendLname();
	}

	@When("user insert phnumber")
	public void user_insert_phnumber() {
		insertion.sendPNum();
	  
	}

	@When("user inert address")
	public void user_inert_address() {
		insertion.sendaddress();
	    
	}

	@When("user insert city")
	public void user_insert_city() {
		insertion.sendcity();
	  
	}

	@When("user insert state")
	public void user_insert_state() {
	insertion.sendstate();
	}

     @When("user inert   zip")
	public void user_inert_zip() {
		insertion.sendpostalcode();
	   
	}
 	@When("user insert country")
 	public void user_insert_country() {
 	    insertion.sendcountry();
 	}

	@When("user insert email")
	public void user_insert_email() {
		insertion.sendemail();
		
	}
	  

	@When("user inert pass")
	public void user_inert_pass() {
		insertion.sendpass();
	  
	}

	@When("user insert cpass")
		public void user_insert_cpass() {
		insertion.sendcpass();
			
		}
	
	

	@When("user insert selectcourse")
	public void user_insert_selectcourse() {
		insertion.sendcourse();
	}
		
	    

	@When("user chick the  checkbox")
	public void user_chick_the_checkbox() {
		Actions action = new Actions(driver);
	     action.scrollToElement(driver.findElement(By.xpath("//input[@name='terms']"))).perform();
		insertion.radio();
		action.scrollToElement(driver.findElement(By.xpath("//button[@class='btn btn-primary']"))).perform();
		
	}
	   

	@When("user click on clickenroll")
	public void user_click_on_clickenroll() {
		
		insertion.click();

		
	}
	   

	@Then("user enroll succefully")
	public void user_enroll_succefully(){
		
		insertion.cancel();
	}

	
	
	
	

}
