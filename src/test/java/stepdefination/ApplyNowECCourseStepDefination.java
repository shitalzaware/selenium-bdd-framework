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

public class ApplyNowECCourseStepDefination {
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
	
	public ApplyNowECCourseStepDefination(TestContextSetup testContextSetup) throws IOException {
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

    

    @When("^Learner Will apply for the course$")
    public void learner_will_apply_for_the_course() throws Throwable {
        applyNowECCourseTile.clickOnApplyNowButton();
    }

    @Then("^Learner validate Enrolled sucessfully on course tile$")
    public void learner_validate_enrolled_sucessfully_on_course_tile() throws Throwable {
        
    }

//    @And("^Learner verify success message should be displayed and validate the (.+) with username$")
//    public void learner_verify_success_message_should_be_displayed_and_validate_the_with_username(String user) throws Throwable {
//        
//    }

    @And("^Salesforce Executive enter Sf loginID and password in SF portal$")
    public void salesforce_executive_enter_sf_loginid_and_password_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate the application form and fetched data in it like (.+), (.+), (.+), (.+), (.+)$")
    public void learner_validate_the_application_form_and_fetched_data_in_it_like_(String user, String pass, String phonenumber, String city, String coursename) throws Throwable {
    	Assert.assertEquals(user,startYourApplicationForm.getDataWithEmailField());
    	Assert.assertEquals(city,startYourApplicationForm.getDataWithCityField());
    	Assert.assertEquals(phonenumber,startYourApplicationForm.getDataWithPhoneNumberField());
    	Assert.assertEquals(coursename,startYourApplicationForm.getDataWithCourseName());
    }

    @And("^Learner fills the data in application form$")
    public void learner_fills_the_data_in_application_form() throws Throwable {
        
    }

    @And("^Learner will submit the form$")
    public void learner_will_submit_the_form() throws Throwable {
        startYourApplicationForm.clickOnSubmitButton();
    }

    @And("^Salesforce Executive validate Account is generated with (.+), (.+), (.+), and verify account Id and GUId is created$")
    public void salesforce_executive_validate_account_is_generated_with_and_verify_account_id_and_guid_is_created(String user, String phonenumber, String nickname) throws Throwable {
        
    }

    @And("^Salesforce Executive make stage verified in Sf Portal$")
    public void salesforce_executive_make_stage_verified_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate tap test pending status on course tile on dashboard$")
    public void learner_validate_tap_test_pending_status_on_course_tile_on_dashboard() throws Throwable {
        
    }

    @And("^Salesforce Executive make stage tap test failed in Sf Portal$")
    public void salesforce_executive_make_stage_tap_test_failed_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate tap test failed status on course tile on dashboard and verify failure popup message comes$")
    public void learner_validate_tap_test_failed_status_on_course_tile_on_dashboard_and_verify_failure_popup_message_comes() throws Throwable {
        
    }

    @And("^Salesforce Executive make stage tap test cleared in Sf Portal$")
    public void salesforce_executive_make_stage_tap_test_cleared_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate interview pending status on course tile on dashboard and verify success popup message comes$")
    public void learner_validate_interview_pending_status_on_course_tile_on_dashboard_and_verify_success_popup_message_comes() throws Throwable {
        
    }

    @And("^Salesforce Executive make stage interview failed in Sf Portal$")
    public void salesforce_executive_make_stage_interview_failed_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate interview failed status on course tile on dashboard and verify failure popup message comes$")
    public void learner_validate_interview_failed_status_on_course_tile_on_dashboard_and_verify_failure_popup_message_comes() throws Throwable {
        
    }

    @And("^Salesforce Executive make stage interview passed in Sf Portal$")
    public void salesforce_executive_make_stage_interview_passed_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate Booking fees pending status on course tile on dashboard and verify success popup message comes$")
    public void learner_validate_booking_fees_pending_status_on_course_tile_on_dashboard_and_verify_success_popup_message_comes() throws Throwable {
        
    }

    @And("^Salesforce Executive check booking fees in Sf Portal$")
    public void salesforce_executive_check_booking_fees_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate Booking fees paid and Application not started status on course tile on dashboard$")
    public void learner_validate_booking_fees_paid_and_application_not_started_status_on_course_tile_on_dashboard() throws Throwable {
       
    }

    @And("^Learner Starts filling the application  form till educational details$")
    public void learner_starts_filling_the_application_form_till_educational_details() throws Throwable {
        
    }

    @And("^Learner click to dashboard button and validate application in progress status on course tile$")
    public void learner_click_to_dashboard_button_and_validate_application_in_progress_status_on_course_tile() throws Throwable {
        
    }

    @And("^Learner continues filling application form$")
    public void learner_continues_filling_application_form() throws Throwable {
        
    }

    @And("^Learner fill remaining application form and submit application$")
    public void learner_fill_remaining_application_form_and_submit_application() throws Throwable {
        
    }

    @And("^Learner validate application grid form$")
    public void learner_validate_application_grid_form() throws Throwable {
        
    }

    @And("^Learner validate application in review status on course tile$")
    public void learner_validate_application_in_review_status_on_course_tile() throws Throwable {
        
    }

    @And("^Salesforce Executive make revision required stage in Sf Portal$")
    public void salesforce_executive_make_revision_required_stage_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner validate Application review done and required revision status on course tile$")
    public void learner_validate_application_review_done_and_required_revision_status_on_course_tile() throws Throwable {
       
    }

    @And("^Learner will again check the data filled in application grid form and submit form$")
    public void learner_will_again_check_the_data_filled_in_application_grid_form_and_submit_form() throws Throwable {
        
    }

    @And("^Learner validate Application in review status in dashboard course tile$")
    public void learner_validate_application_in_review_status_in_dashboard_course_tile() throws Throwable {
        
    }

    @And("^Salesforce Executive make Application accepted stage in Sf Portal$")
    public void salesforce_executive_make_application_accepted_stage_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner will validate application accepted and fees pending status on course tile in dashboard$")
    public void learner_will_validate_application_accepted_and_fees_pending_status_on_course_tile_in_dashboard() throws Throwable {
        
    }

    @And("^Salesforce Executive make payment first installment checked in Sf Portal$")
    public void salesforce_executive_make_payment_first_installment_checked_in_sf_portal() throws Throwable {
        
    }

    @And("^Learner will validate Fees paid status in course tile$")
    public void learner_will_validate_fees_paid_status_in_course_tile() throws Throwable {
        
    }

    @And("^salesforce Executive make enrolled stage in Sf Portal$")
    public void salesforce_executive_make_enrolled_stage_in_sf_portal() throws Throwable {
        
    }
    
    @Given("^Learner in on home page$")
    public void learner_in_on_home_page() throws Throwable {
        
    }

    @When("^Learner apply for the course$")
    public void learner_apply_for_the_course() throws Throwable {
        
    }

    @And("^Learner try register with username: (.+) and password: (.+)$")
    public void learner_try_register_with_username_and_password(String user, String pass) throws Throwable {
        
    }

    @And("^Learner fill onboarding pages and click logout button$")
    public void learner_fill_onboarding_pages_and_click_logout_button() throws Throwable {
        
    }

    @And("^Learner navigate to course page$")
    public void learner_navigate_to_course_page() throws Throwable {
        
    }
    
    @And("^Learner try to log in with username: (.+) and password: (.+)$")
    public void learner_try_to_log_in_with_username_and_password(String user, String pass) throws Throwable {
        
    }
}
