package stepdefination;

import java.io.IOException;

import org.testng.Assert;

import PageObjects.ChangePasswordPage;
import PageObjects.DashboardPage;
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

public class ChangePasswordStepDefinition {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public ChangePasswordPage changePassword;
	public ViewProfilePage viewProfile;
	public DashboardPage dashboard;
	public ProfileWidgetPage profileWidget; 
	public MyApplicationPage myApplication;
	public OnBoardingPage onBoarding;
	
	public ChangePasswordStepDefinition(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
		this.changePassword = testContextSetup.pageOjectManager.getChangePassword();
	    this.viewProfile= testContextSetup.pageOjectManager.getViewProfilePage();
	    this.dashboard = testContextSetup.pageOjectManager.getdashboardPage();
	    this.profileWidget = testContextSetup.pageOjectManager.getprofileWidgetPage();
	    this.myApplication = testContextSetup.pageOjectManager.getMyApplicationPage();
	    this.onBoarding = testContextSetup.pageOjectManager.getOnBoardingPage();
	}
	
    @When("^Learner fills Current pass : (.+)$")
    public void user_fills_current_pass_(String currentpass) throws Throwable {
    	changePassword.enterCurrentPasswordInTextField(currentpass);
    	Thread.sleep(2000);
    }

    @And("^Learner verify success message should be displayed and validate the (.+) with username$")
    public void user_verify_success_message_should_be_displayed_and_validate_the_with_username(String user) throws Throwable {
    	Assert.assertTrue(dashboard.validateSuccessMessagePopUpAfterLogin());
    	Thread.sleep(2000);
        Assert.assertTrue(dashboard.getSuccessMessageTextPopUpAfterLogin().contains(user));
    	Thread.sleep(2000);
    }

    @And("^Learner click on profile icon and enter in change password$")
    public void user_click_on_profile_icon_and_enter_in_change_password() throws Throwable {
       landing.clickOnAvtar();
       Thread.sleep(2000);
       changePassword.clickOnChangePasswordTab();
       Thread.sleep(2000);
    }

    @And("^Learner fills Set password : (.+)$")
    public void user_fills_set_password_(String setpass) throws Throwable {
    	changePassword.enterNewPasswordTextField(setpass);
    	Thread.sleep(2000);
    }

    @And("^Learner fills Confirm new password : (.+)$")
    public void user_fills_confirm_new_password_(String confirmnewpass) throws Throwable {
    	changePassword.enterConfirmNewPasswordTextField(confirmnewpass);
    	Thread.sleep(2000);
    	changePassword.clickOnUpdateNow();
    	Thread.sleep(4000);
    }
    
    @Then("^validate the profile icon is displaying and Success message will appeared for change password$")
    public void validate_the_profile_icon_is_displaying_and_success_message_will_appeared_for_change_password() throws Throwable {
    	
    	Assert.assertTrue(changePassword.validateSuccessPopUpAfterChangePassword());
    	Thread.sleep(2000);
    	Assert.assertTrue(landing.validateProfileIcon());
    	Thread.sleep(2000);
    }
}
