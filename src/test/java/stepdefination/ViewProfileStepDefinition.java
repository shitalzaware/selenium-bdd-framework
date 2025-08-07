package stepdefination;

import java.io.IOException;

import org.testng.Assert;

import PageObjects.ChangePasswordPage;
import PageObjects.LandingPage;
import PageObjects.ViewProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.TestContextSetup;

public class ViewProfileStepDefinition {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public ViewProfilePage viewProfile;
	
	public ViewProfileStepDefinition(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
		this.viewProfile =testContextSetup.pageOjectManager.getViewProfilePage();
		
	}
	
    @When("^Learner click on profile icon and enter in view profile$")
    public void learner_click_on_profile_icon_and_enter_in_view_profile() throws Throwable {
	       landing.clickOnAvtar();
	       viewProfile.clickOnViewProfileTab();
	       Assert.assertTrue(viewProfile.validateProfileSticker());
	       Thread.sleep(2000);
	}
	
    @Then("^Learner validate emailId having \"([^\"]*)\" icon$")
    public void learner_validate_emailid_having_something_icon(String strArg1) throws Throwable {
    	Assert.assertTrue(viewProfile.getVerifiedOnOnEmailId().contains(strArg1));
    	Thread.sleep(2000);
    }

    @And("^Learner validate Phone Number having \"([^\"]*)\" icon$")
    public void learner_validate_phone_number_having_something_icon(String strArg1) throws Throwable {
        Assert.assertTrue(viewProfile.getVerifyNowOnPhoneNumber().contains(strArg1));
        Thread.sleep(2000);
    }
    
    @Given("^Learner logged in with google username: (.+) and password: (.+)$")
    public void learner_logged_in_with_google_username_and_password(String gmail, String pass) throws Throwable {
    	landing.clickLogInButton();
    	Thread.sleep(2000);
    	landing.clickOnGoogleLogIn();
    	Thread.sleep(2000);
    	landing.enterUsernameOnGoogleLogIn(gmail);
    	Thread.sleep(2000);
    	landing.clickOnNextEmailButtonOnGoogleLogIn();
    	Thread.sleep(2000);
        landing.enterPasswordOnGoogleLogIn(pass);
        Thread.sleep(2000);
        landing.clickOnNextPassButtonOnGoogleLogIn();
        Thread.sleep(4000);
    }
    
    @Then("^Learner validate GmailId having \"([^\"]*)\" icon$")
    public void learner_validate_gmailid_having_something_icon(String strArg1) throws Throwable {
    	Assert.assertTrue(viewProfile.getVerifiedfieldOnGmailId().contains(strArg1));
    	Thread.sleep(2000);
    }
	
    @And("^Learner verify Phone Number having \"([^\"]*)\" icon$")
    public void learner_verify_phone_number_having_something_icon(String strArg1) throws Throwable {
        Assert.assertTrue(viewProfile.getVerifyNowOnPhoneNumberInGoogle().contains(strArg1));
        Thread.sleep(2000);
    }
    
    @Then("^Learner validate emailId having \"([^\"]*)\" icon1$")
    public void learner_validate_emailid_having_something_icon1(String strArg1) throws Throwable {
    	Assert.assertTrue(viewProfile.getVerifyNowOnOnEmailId().contains(strArg1));
    	Thread.sleep(2000);
    }

    @And("^Learner validate Phone Number having \"([^\"]*)\" icon1$")
    public void learner_validate_phone_number_having_something_icon1(String strArg1) throws Throwable {
        Assert.assertTrue(viewProfile.getVerifiedfieldOnPhoneNumber().contains(strArg1));
        Thread.sleep(2000);
    }
    
    //fill data on page
    @Then("^Learner validate success message is displayed while saving changes$")
    public void learner_validate_success_message_is_displayed_while_saving_changes() throws Throwable {
        Assert.assertTrue(viewProfile.validateSuccessPopUpForSavedChanges());
    }

    @And("^Learner fills the data in fields like (.+), (.+), (.+), (.+), (.+)$")
    public void learner_fills_the_data_in_fields_like_(String firstname, String lastname, String dateofbirth, String aboutme, String gender) throws Throwable {
      
    	viewProfile.fillDataInFirstnameField(firstname);
        viewProfile.fillDataInLastnameField(lastname);
        viewProfile.fillDataInCalenderField(dateofbirth);
        viewProfile.fillDataInAboutMeField(aboutme);
        viewProfile.clickOnRadioButton(gender);
        viewProfile.clickSaveChangesButton();
        Thread.sleep(4000);
    }
	
}
