package stepdefination;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.request.body.Body;

import PageObjects.DashboardPage;
import PageObjects.EnterOTPPage;
import PageObjects.LandingPage;
import PageObjects.MyApplicationPage;
import PageObjects.OnBoardingPage;
import PageObjects.ProfileWidgetPage;
import PageObjects.ViewProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.TestContextSetup;

public class LogInPageStepDefination {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public ViewProfilePage viewProfile;
	public DashboardPage dashboard;
	public ProfileWidgetPage profileWidget; 
	public MyApplicationPage myApplication;
	public OnBoardingPage onBoarding;
	public EnterOTPPage enterOTP;
	public String user1;
	
	
	public LogInPageStepDefination(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
	    this.viewProfile= testContextSetup.pageOjectManager.getViewProfilePage();
	    this.dashboard = testContextSetup.pageOjectManager.getdashboardPage();
	    this.profileWidget = testContextSetup.pageOjectManager.getprofileWidgetPage();
	    this.myApplication = testContextSetup.pageOjectManager.getMyApplicationPage();
	    this.onBoarding = testContextSetup.pageOjectManager.getOnBoardingPage();
	    this.enterOTP = testContextSetup.pageOjectManager.getEnterOTPPage();
	}

	@Given("^Learner is on landing page$")
    public void user_is_on_landing_page() throws Throwable {  
		Assert.assertTrue(landing.getLandingPageTitle().contains("Elearning"));
		Thread.sleep(2000);
	}
	
	@And("^Learner enter in LogIn page$")
    public void user_enter_login_page() throws Throwable {
		 landing.clickLogInButton();
		 Thread.sleep(2000);
    }

    @When("^Learner enters (.+) and pass (.+)$")
    public void user_enters_and_pass(String user, String pass) throws Throwable {
    	
        landing.sendValidDataInUserTextBox(user);
        Thread.sleep(2000);
        landing.clickOnContinueButton();
        Thread.sleep(2000);
        landing.sendValidDataInPassTextBox(pass);
        Thread.sleep(2000);
        landing.clickOnContinue1Button();
        Thread.sleep(2000);
    }

    @Then("^validate the profile icon is displaying and Success message will popsUp$")
    public void validate_the_profile_icon_is_displaying_and_success_message_will_popsup() throws Throwable {
    	Assert.assertTrue(dashboard.validateSuccessMessagePopUpAfterLogin());
    	Thread.sleep(2000);
    	Assert.assertTrue(landing.validateProfileIcon());
    	Thread.sleep(2000);
    }

    @And("^Learner can validate username of (.+) and displayed on profile icon should be same$")
    public void user_can_validate_username_of_and_displayed_on_profile_icon_should_be_same(String user) throws Throwable {
    	
    	testContextSetup.testBase.driver.navigate().refresh();
    	Thread.sleep(2000);
    	landing.clickOnAvtar();
    	Thread.sleep(4000);
    	testContextSetup.actualuser=landing.getUserNameFromProfile();
    	Assert.assertTrue(user.equalsIgnoreCase(testContextSetup.actualuser));
        Thread.sleep(2000);
    }
    
    //new user
    @When("^user enters username (.+) and set password1 (.+)$")
    public void user_enters_username_and_set_password(String username, String password) throws Throwable {
    	landing.clickLogInButton();
    	Thread.sleep(2000);
    	landing.sendValidDataInUserTextBox(username);
    	Thread.sleep(2000);
        landing.clickOnContinueButton();
        Thread.sleep(2000);
    	landing.sendValidDataInPassTextBoxForNewUser(password);
    	Thread.sleep(2000);
        }

    @Then("^validate the profile icon is visible$")
    public void validate_the_profile_icon_is_visible() throws Throwable {
      Assert.assertTrue(landing.validateProfileIcon());
    }
    
    @Then("^validate the profile icon is displaying and Success message will popsUp for user$")
    public void validate_the_profile_icon_is_displaying_and_success_message_will_popsup_for_user() throws Throwable {
    	Assert.assertTrue(landing.validateSuccessMessagePopUpAfterLoginNewUser());
        System.out.println("Success message popup is displayed");
    	Assert.assertTrue(landing.validateProfileIcon());
    }
    
    //GooglelogIn 
    

      
    
    @And("^Learner can validate username displayed on profile icon$")
    public void learner_can_validate_username_displayed_on_profile_icon() throws Throwable {
    	testContextSetup.testBase.driver.navigate().refresh();
    	Thread.sleep(2000);
    	landing.clickOnAvtar();
    	Thread.sleep(4000);
        Assert.assertTrue(profileWidget.validatePrimaryContactDetails());
    }
    
    @And("^Learner can validate phone number (.+) and displayed on profile icon should be same$")
    public void learner_can_validate_phone_number_and_displayed_on_profile_icon_should_be_same(String phone) throws Throwable {
    	testContextSetup.testBase.driver.navigate().refresh();
    	Thread.sleep(2000);
    	landing.clickOnAvtar();
    	Thread.sleep(2000);
    	Assert.assertTrue(profileWidget.getTextOnPrimaryContactDetails().contains(phone));
        Thread.sleep(2000);
    }
    
    @And("^learner click on Profile Icon$")
    public void learner_click_on_profile_icon() throws Throwable {
       landing.clickOnAvtar();
       Thread.sleep(2000);
    }

    @And("^Learner can validate secondary contact detail like (.+), (.+) displayed on profile icon should be same$")
    public void learner_can_validate_secondary_contact_detail_like_displayed_on_profile_icon_should_be_same(String nickname, String phoneemail) throws Throwable {
        Assert.assertTrue(nickname.equalsIgnoreCase(profileWidget.getTextOnNickNameOnProfileWidget()));
        Assert.assertTrue(profileWidget.getTextOnSecondaryContactDetails().contains(phoneemail));
    }
    
    @And("^Learner can validate secondary as mail contact detail like (.+), (.+) displayed on profile icon should be same$")
    public void learner_can_validate_secondary_contact_as_mail_detail_like_displayed_on_profile_icon_should_be_same(String nickname, String phoneemail) throws Throwable {
        Assert.assertTrue(nickname.equalsIgnoreCase(profileWidget.getTextOnNickNameOnProfileWidget()));
        String mail = profileWidget.getTextOnSecondaryContactDetails().split("@")[0];
        Assert.assertTrue(phoneemail.contains(mail));
    }
    
    @When("^Learner enters1 (.+) and pass (.+)$")
    public void user_enters1_and_pass(String user, String pass) throws Throwable {
        landing.sendValidDataInUserTextBox(user);
        Thread.sleep(2000);
        landing.clickOnContinueButton();
        Thread.sleep(2000);

        landing.sendValidDataInPassTextBox(pass);
        Thread.sleep(2000);
//      landing.clickOnContinue1Button();
        landing.clickOnProceedButtonOnNewUser();
        Thread.sleep(5000);
		String emailBody = testContextSetup.genericUtils.getOtpMainBodyFromMail(user);
		String expected = landing.getOtpFromMail(emailBody);
        enterOTP.fillDataInOTPTextbox(expected);
        Thread.sleep(2000);
        landing.clickOnContinue1Button();
        Thread.sleep(4000);
    }
    
    @Then("^validate the profile icon is displaying and Success message will popsUp for new user$")
    public void validate_the_profile_icon_is_displaying_and_success_message_will_popsup_for_new_user() throws Throwable {
    	
    	Assert.assertTrue(landing.validateProfileIcon());
    	Thread.sleep(2000);
    }
    
    @Then("^Learner can validate onboariding page title$")
    public void learner_can_validate_onboariding_page_title() throws Throwable {
      Assert.assertTrue(onBoarding.validateTellUsMorelabel());
    }

}
