package stepdefination;

import java.io.IOException;

import org.testng.Assert;

import PageObjects.CountryCodePage;
import PageObjects.InternationalUserViaULJPage;
import PageObjects.LandingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.TestContextSetup;

public class InternationalUserViaULJStepdefinition {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public CountryCodePage countryCode;
	public InternationalUserViaULJPage internationalUserViaULJ;
	
	public InternationalUserViaULJStepdefinition(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
	    this.countryCode=testContextSetup.pageOjectManager.getCountryCodePage();
	    this.countryCode=testContextSetup.pageOjectManager.getCountryCodePage();
	    this.internationalUserViaULJ = testContextSetup.pageOjectManager.getInternationalUserViaULJPage();
	}

    
    @And("^Learner click on country flag Icon$")
    public void learner_click_on_country_flag_icon() throws Throwable {
       countryCode.clickOnCountryFlagIcon();
       Thread.sleep(2000);
    }
    @Then("^Learner validate Error message is showing below phone number textfield$")
    public void learner_validate_error_message_is_showing_below_phone_number_textfield() throws Throwable {
        Assert.assertTrue(internationalUserViaULJ.getErrorMessageBelowPhoneNumber());
        Thread.sleep(2000);
    }

    @And("^Learner enter (.+) from suggestion box$")
    public void learner_enter_from_suggestion_box(String countryflag) throws Throwable {
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(countryflag);
        Thread.sleep(2000);
        internationalUserViaULJ.selectCountryFromDropdown(countryflag);
        Thread.sleep(2000);
    }
    
    @And("^Learner validate country flag is visible$")
    public void learner_validate_country_flag_is_visible() throws Throwable {
        Assert.assertTrue(countryCode.validatecountryFlagIcon());
    }

}
