package stepdefination;

import java.io.IOException;

import org.testng.Assert;

import PageObjects.ApplyNowECCourseTilePage;
import PageObjects.ApplyNowEECourseTilePage;
import PageObjects.DashboardPage;
import PageObjects.LandingPage;
import PageObjects.MyApplicationPage;
import PageObjects.OnBoardingPage;
import PageObjects.PaymentPortalPage;
import PageObjects.ProfileWidgetPage;
import PageObjects.StartYourApplicationFormPage;
import PageObjects.ViewProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.TestBase;
import util.TestContextSetup;

public class ApplyNowEECourseStepDefination {
	public TestContextSetup testContextSetup;
	public LandingPage landing;
	public ViewProfilePage viewProfile;
	public DashboardPage dashboard;
	public ProfileWidgetPage profileWidget; 
	public MyApplicationPage myApplication;
	public OnBoardingPage onBoarding;
	public ApplyNowEECourseTilePage applyNowEECourseTile;
	public ApplyNowECCourseTilePage applyNowECCourseTile;
	public PaymentPortalPage paymentPortal;
	public StartYourApplicationFormPage startYourApplicationForm;
	
	
	public ApplyNowEECourseStepDefination(TestContextSetup testContextSetup) throws IOException {
		this.testContextSetup = testContextSetup;
		this.landing =testContextSetup.pageOjectManager.getLandingPageObject();
	    this.viewProfile= testContextSetup.pageOjectManager.getViewProfilePage();
	    this.dashboard = testContextSetup.pageOjectManager.getdashboardPage();
	    this.profileWidget = testContextSetup.pageOjectManager.getprofileWidgetPage();
	    this.myApplication = testContextSetup.pageOjectManager.getMyApplicationPage();
	    this.onBoarding = testContextSetup.pageOjectManager.getOnBoardingPage();
	    this.applyNowEECourseTile = testContextSetup.pageOjectManager.getApplyNowEECourseTilePage();
	    this.applyNowECCourseTile = testContextSetup.pageOjectManager.getApplyNowECCourseTilePage();
	    this.paymentPortal = testContextSetup.pageOjectManager.getPaymentPortalPage();
	    this.startYourApplicationForm = testContextSetup.pageOjectManager.getStartYourApplicationFormPage();
	}
	
    @Given("^Learner navigate to course details page$")
    public void learner_navigate_to_course_details_page() throws Throwable {
        testContextSetup.genericUtils.navigateToURL(TestBase.getPropertyFromfiles("EE_CourseUrl"));
    }
    
    @When("^Learner Will apply for the EEcourse$")
    public void learner_will_apply_for_the_EEcourse() throws Throwable {
        applyNowEECourseTile.clickOnEnrolNowButton();
        Thread.sleep(2000);
    }

    @And("^Learner try to logg in with username: (.+) and password: (.+)$")
    public void learner_try_to_logg_in_with_username_and_password(String user, String pass) throws Throwable {
        landing.clickLogInButton();
        landing.sendValidDataInUserTextBox(user);
        landing.clickOnContinueButton();
        Thread.sleep(2000);
        landing.sendValidDataInPassTextBox(pass);
        landing.clickOnContinue1Button();
        Thread.sleep(2000);
    }
    
    @And("^Learner validate the application form for EE and fetched data in it like (.+), (.+), (.+), (.+), (.+)$")
    public void learner_validate_the_application_form_for_EE_and_fetched_data_in_it_like_(String user, String pass, String phonenumber, String city, String coursename) throws Throwable {
    	Assert.assertEquals(user,startYourApplicationForm.getDataWithEmailField());
    	Assert.assertEquals(city,startYourApplicationForm.getDataWithCityField());
    	Assert.assertEquals(phonenumber,startYourApplicationForm.getDataWithPhoneNumberField());
    	Assert.assertEquals(coursename,startYourApplicationForm.getDataWithCourseName());
    }
	
    @And("^Learner try to log in with username: (.+) and password: (.+)And Learner fill onboarding pages for registration$")
    public void learner_try_to_log_in_with_username_and_password_and_learner_fill_onboarding_pages_for_registration(String user, String pass) throws Throwable {
        
    }
    
    @And("^Learner will submit the form for EE course$")
    public void learner_will_submit_the_form_for_EE_course() throws Throwable {
        startYourApplicationForm.clickOnSubmitButton();
    }

    
    @Then("^Learner validate Enrolled status on course tile$")
    public void learner_validate_enrolled_status_on_course_tile() throws Throwable {
        
    }

    @And("^Learner will make payment on Avenue portal$")
    public void learner_will_make_payment_on_avenue_portal() throws Throwable {
        Assert.assertTrue(paymentPortal.validateCourseName());
        Assert.assertTrue(paymentPortal.validateImageOnPaymentPage());
        Assert.assertTrue(paymentPortal.validateInstructionPopUp());
        Assert.assertTrue(paymentPortal.validatePaymentAmountField());
        Assert.assertTrue(paymentPortal.validatePaymentLabel());
        Assert.assertTrue(paymentPortal.validatePrivacyPolicy());
        Assert.assertTrue(paymentPortal.validateRefundPolicy());
    	paymentPortal.clickOnProceedButton();
    	paymentPortal.clickOnSelectBankTab();
    	paymentPortal.clickOnAvenueTestOptionOnDropD();
    	paymentPortal.clickOnmakePaymentButton();
    	Thread.sleep(2000);
    	Assert.assertTrue(paymentPortal.validatePaymentSuccessFulTiltle());
    	paymentPortal.clickOnBackToDashboardButton();
    	Thread.sleep(2000);
    }

    
}
