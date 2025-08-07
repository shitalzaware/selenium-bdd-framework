package stepdefination;

import java.io.IOException;

import org.testng.Assert;

import PageObjects.CountryCodePage;
import PageObjects.LandingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.TestContextSetup;

public class CountrycodeStepDefination {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public CountryCodePage countryCode;
	
	public CountrycodeStepDefination(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
	    this.countryCode=testContextSetup.pageOjectManager.getCountryCodePage();
	}

	 @Given("^Learner is on \"([^\"]*)\" Login Screen$")
	    public void learner_is_on_something_login_screen(String strArg1) throws Throwable {
		 Assert.assertTrue(landing.getLandingPageTitle().contains("Elearning"));
		 Thread.sleep(2000);
		 landing.clickLogInButton();
		 Thread.sleep(2000);
		 Assert.assertTrue(countryCode.getWelcomeToTimesLabel().equalsIgnoreCase(strArg1));
		 }

	    @When("^Learner enter non registered (.+)$")
	    public void learner_enter_non_registered(String phonenumber) throws Throwable {
	    	landing.sendValidDataInUserTextBox(phonenumber);
	    	Thread.sleep(2000);
	    	
	    }

	    @Then("^Learner validate \"([^\"]*)\" Login screen should appear$")
	    public void learner_validate_something_login_screen_should_appear(String strArg1) throws Throwable {
    	Assert.assertTrue(countryCode.getJoinTimesLabel().equalsIgnoreCase(strArg1));
    	Thread.sleep(2000);
	    }

	    @And("^Learner Verify (.+) should appeared$")
	    public void learner_verify_should_appeared(String countryflag) throws Throwable {
	      Assert.assertTrue(countryCode.validatecountryFlagIcon());
	      Thread.sleep(2000);
	      Assert.assertTrue(countryCode.getCountryFlagIcon().contains(countryflag));
	      Thread.sleep(2000);
	    }
	    
	    @When("^Learner enter registered (.+)$")
	    public void learner_enter_registered(String phonenumber) throws Throwable {
	    	landing.sendValidDataInUserTextBox(phonenumber);
	    	Thread.sleep(2000);
	    	
	    }
	    
	    @Then("^Learner validate \"([^\"]*)\" Login screen should display$")
	    public void learner_validate_something_login_screen_should_display(String strArg1) throws Throwable {
    	      
	    	Assert.assertTrue(countryCode.getWelcomeBackLabel().equalsIgnoreCase(strArg1));
	    	Thread.sleep(2000);
	    }
	    
	    @Then("^Learner validate \"([^\"]*)\" screen should display$")
	    public void learner_validate_something_screen_should_display(String strArg1) throws Throwable {
	       
	    	Assert.assertTrue(countryCode.getForgotPassLablel().equalsIgnoreCase(strArg1));
	    	Thread.sleep(2000);
	    }

	    @And("^Learner click on forgot password$")
	    public void leaener_click_on_forgot_password() throws Throwable {
	      countryCode.clickOnForgotPasswordButton();
	      Thread.sleep(2000);
	    }
	    
	    @And("^Learner click on Continue button$")
	    public void learner_click_on_continue_button() throws Throwable {
	    	landing.clickOnContinueButton();
	    	Thread.sleep(2000);
	    }


}
