package stepdefination;

import static org.junit.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import PageObjects.ApplyNowECCourseTilePage;
import PageObjects.ApplyNowEECourseTilePage;
import PageObjects.ChangePasswordPage;
import PageObjects.CountryCodePage;
import PageObjects.DashboardPage;
import PageObjects.EnterOTPPage;
import PageObjects.InternationalUserViaULJPage;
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
import util.GenericUtils;
import util.TestBase;
import util.TestContextSetup;

public class ULJLoginFlowWithEmail_ID_StepDefination {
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
	public InternationalUserViaULJPage internationalUserViaULJ;
	public EnterOTPPage enterOTP;
	public CountryCodePage countryCode;
	public ChangePasswordPage changePassWord;
	
	public ULJLoginFlowWithEmail_ID_StepDefination(TestContextSetup testContextSetup) throws IOException {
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
	    this.internationalUserViaULJ = testContextSetup.pageOjectManager.getInternationalUserViaULJPage();
	    this.enterOTP = testContextSetup.pageOjectManager.getEnterOTPPage();
	    this.countryCode = testContextSetup.pageOjectManager.getCountryCodePage();
	    this.changePassWord = testContextSetup.pageOjectManager.getChangePassword();
	    
	}

	@Given("^Learner is on home page$")
    public void learner_is_on_home_page() throws Throwable {
        Assert.assertTrue(landing.getLandingPageTitle().contains("TimesPro"));
    }

    @When("^Learner enters username (.+)$")
    public void learner_enters_username(String user) throws Throwable {
        landing.sendValidDataInUserTextBox(user);
        landing.clickOnContinueButton();
    }

    @And("^Learner click on login button$")  
    public void Learner_click_on_login_button() throws Throwable {
		 landing.clickLogInButton();
		 Thread.sleep(2000);
    }

    @And("^Learner validate elements on LogIn page$")
    public void learner_validate_elements_on_login_page() throws Throwable {
    	Assert.assertTrue(landing.validateImageOnLogInScreen());
        Assert.assertTrue(landing.validateYourEmailOrPhoneField());
        Assert.assertTrue(landing.validateContinueButton());
        Assert.assertTrue(landing.validateTermsAndCondLink());
        Assert.assertTrue(landing.validatePolicyLink());
        Assert.assertTrue(landing.validateWelcomeTitleLabel());
        Assert.assertTrue(landing.validateBackIcon());
    }

    @And("^Learner validates elements present on \"([^\"]*)\" login page$")
    public void learner_validates_elements_present_on_something_login_page(String strArg1) throws Throwable {
    	Assert.assertTrue(landing.validateYourEmailOrPhoneField());
    	Assert.assertTrue(landing.validateJoinTimesTitleLabel());
        Assert.assertTrue(landing.validateProceedButton());
        Assert.assertTrue(landing.validateKeepMeSignedInButton());   
        Assert.assertTrue(landing.validateBackIcon());
        Assert.assertTrue(landing.validateShowPasswordIcon());
        Assert.assertTrue(landing.getTextOnJoinTimesTitleLabel().equalsIgnoreCase(strArg1));    
    }

    @And("^Learner set new password (.+)$")
    public void learner_set_new_password(String pass) throws Throwable {
        landing.sendValidDataInPassTextBoxForNewUser(pass);
        Thread.sleep(1000);
        landing.clickOnProceedButtonOnNewUser();
        Thread.sleep(5000);
    }

    @And("^Learner validates elements visible on \"([^\"]*)\" screen$")
    public void learner_validates_elements_visible_on_something_screen(String strArg1) throws Throwable {
    	Assert.assertTrue(enterOTP.validateCloseIcon());
    	Assert.assertTrue(enterOTP.validateContinueButton());
    	Assert.assertTrue(enterOTP.validateEditIconOnEmailField());
    	Assert.assertTrue(enterOTP.validateEmailIcon());
    	Assert.assertTrue(enterOTP.validateEmailTextField());
    	Assert.assertTrue(enterOTP.validateOTPTextbox());
    	Assert.assertTrue(enterOTP.validateImageOnOTPScreen());
    	Assert.assertTrue(enterOTP.validateInstructionOnOTPScreen());
    	//Assert.assertTrue(enterOTP.validateResendButton());
    	Assert.assertTrue(enterOTP.validateVerifyOTPTitle());
    	Assert.assertTrue(enterOTP.getDataWithVerifyOTPTitle().equalsIgnoreCase(strArg1));
    }

    @And("^Learner Enter OTP From mail fetched from (.+) mailId$")
    public void learner_enter_otp_from_mail_fetched_from_mailid(String user) throws Throwable {
    	
        String emailBody = testContextSetup.genericUtils.getOtpMainBodyFromMail(user);
        String otp = landing.getOtpFromMail(emailBody);
        enterOTP.fillDataInOTPTextbox(otp);
        enterOTP.clickOnContinueButton();
        Thread.sleep(3000);
    }
    

    @And("^Learner validates \"([^\"]*)\" Onbording page and element present on it$")
    public void learner_validates_something_onbording_page_and_element_present_on_it(String strArg1) throws Throwable {
    	Assert.assertTrue(onBoarding.validateCityTextBox());
    	Assert.assertTrue(onBoarding.validateCountryFlagIcon());
    	Assert.assertTrue(onBoarding.validateFullNameTextBoxOnBoarding());
    	Assert.assertTrue(onBoarding.validateImageInOnboardingPage1());
    	Assert.assertTrue(onBoarding.validateInstructionLabelOnboardingPage1());
    	Assert.assertTrue(onBoarding.validateMobileNumberTextBoxOnBoarding());
    	Assert.assertTrue(onBoarding.validateSubmit1Button());
    	Assert.assertTrue(onBoarding.validateProfileIconOnboardingPage1());
    	Assert.assertTrue(onBoarding.validateSkipButtonOnboardingPage1());
    	Assert.assertTrue(onBoarding.validateTellUsMorelabel());
    	Assert.assertTrue(onBoarding.validateTimesLogoOnboardingPage1());
    	Assert.assertTrue(onBoarding.getTextOnTellUsMorelabel().equalsIgnoreCase(strArg1));    	
    }

    @And("^Learner click to country flag$")
    public void learner_click_to_country_flag() throws Throwable {
    	onBoarding.clickOnCountryFlagIcon();
    	Assert.assertTrue(onBoarding.validateCountryFlagDropD());
    }

    @And("^Learner validate that first four countries in dropdown will be \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\"and\"([^\"]*)\"$")
    public void learner_validate_that_first_four_countries_in_dropdown_will_be_something_something_somethingandsomething(String strArg1, String strArg2, String strArg3, String strArg4) throws Throwable {
    	Assert.assertTrue(internationalUserViaULJ.getFirstCountry().contains(strArg1));
        Assert.assertTrue(internationalUserViaULJ.getSecondCountry().contains(strArg2));
        Assert.assertTrue(internationalUserViaULJ.getThirdCountry().contains(strArg3));
        Assert.assertTrue(internationalUserViaULJ.getFourthCountry().contains(strArg4));
    }

    @And("^Learner select country flag$")
    public void learner_select_country_flag() throws Throwable {
    	internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(4, 4));
        Thread.sleep(1000);
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(4, 4));
        Thread.sleep(1000);
    }

    @And("^Learner fills the users personal details on first onboarding page$")
    public void learner_fills_the_users_personal_details_on_first_onboarding_page() throws Throwable {
        onBoarding.fillValidDetailsInFullNameTextBox(GenericUtils.readexcelData(2, 4));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInMobileNumberTextBox(GenericUtils.readexcelData(3, 4));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInQualificationDropdown(GenericUtils.readexcelData(6, 4));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInWorkExperienceDropdown(GenericUtils.readexcelData(7, 4));
        Thread.sleep(2000);
        onBoarding.fillValidDetailsInCityDropdown(GenericUtils.readexcelData(8, 4));
        Thread.sleep(2000);
        onBoarding.clickSubmit1ButtonInStage1();
        Thread.sleep(2000);
    }
   
    @And("^Learner will validate categories on second onboarding page$")
    public void learner_will_validate_categories_on_second_onboarding_page() throws Throwable {
    	Assert.assertTrue(onBoarding.validateCategoryTabs());
    	Assert.assertTrue(onBoarding.validateImageInOnboardingPage2());
    	Assert.assertTrue(onBoarding.validateInstructionLabelOnboardingPage2());
    	Assert.assertTrue(onBoarding.validateLetUsCostmizeLabel());
    	Assert.assertTrue(onBoarding.validateNextbutton1());
    	Assert.assertTrue(onBoarding.validateProfileIconOnboardingPage2());
    	Assert.assertTrue(onBoarding.validateSkipButtonOnboardingPage2());
    	Assert.assertTrue(onBoarding.validatetImesLogoOnboardingPage2());
    }

    @And("^Learner will s elect category$")
    public void learner_will_select_category() throws Throwable {
        onBoarding.clickCategoryTabinSecondPage(GenericUtils.readexcelData(9, 2));
        onBoarding.clickOnNextButton1();
        Thread.sleep(2000);
    }

    @And("^Learner will validate courses on third onboarding page$")
    public void learner_will_validate_courses_on_third_onboarding_page() throws Throwable {
    	Assert.assertTrue(onBoarding.validateBackButtonOnboarding3());
    	Assert.assertTrue(onBoarding.validateCoursesTabs());
    	Assert.assertTrue(onBoarding.validateIAmInterestedLabel());
    	Assert.assertTrue(onBoarding.validateImageInOnboardingPage3());
    	Assert.assertTrue(onBoarding.validateInstructionLabelOnboardingPage3());
    	Assert.assertTrue(onBoarding.validateProfileIconOnboardingPage3());
    	Assert.assertTrue(onBoarding.validateSkipButtonOnboardingPage3());
    	Assert.assertTrue(onBoarding.validateSubmitButton());
    	Assert.assertTrue(onBoarding.validateTimesLogoOnboardingPage3()); 
    }

    @And("^Learner will choose courses$")
    public void learner_will_choose_courses() throws Throwable {
        onBoarding.clickCourseTabsInThirdPage(GenericUtils.readexcelData(10, 2), GenericUtils.readexcelData(11, 2), GenericUtils.readexcelData(12, 2));
        Thread.sleep(2000);
        onBoarding.clickOnSubmitButton();
        Thread.sleep(8000);
    }

    @And("^Learner will validate the profile icon is displaying and Success message will popsUp having (.+)$")
    public void learner_will_validate_the_profile_icon_is_displaying_and_success_message_will_popsup_having(String user) throws Throwable {
    	Assert.assertTrue(landing.validateSuccessMessagePopUpAfterLoginNewUser());
        Assert.assertTrue(landing.getTextOnsuccessPopUpAfterLogInNewuser().equalsIgnoreCase(user));
    }

    @And("^Learner clicks on Profile Icon Avtar$")
    public void learner_clicks_on_profile_icon_avtar() throws Throwable {
    	landing.clickOnAvtar();
    	Thread.sleep(10000);
    }

    @And("^Learner validates Primary contact (.+), secondary contact,and Full name$")
    public void learner_validates_primary_contact_secondary_contactand_full_name(String user) throws Throwable {
    	Assert.assertTrue(profileWidget.getTextOnNickNameOnProfileWidget().equalsIgnoreCase(GenericUtils.readexcelData(2, 4))); 
    	Assert.assertTrue(profileWidget.getTextOnPrimaryContactDetails().equalsIgnoreCase(user)); 
    	Assert.assertTrue(profileWidget.getTextOnSecondaryContactDetails().contains(GenericUtils.readexcelData(3, 4))); 
    }

    @And("^Learner validates verify now button is showing on profile widget$")
    public void learner_validates_verify_now_button_is_showing_on_profile_widget() throws Throwable {
    	Assert.assertTrue(profileWidget.validateVerifyButton());
    }

    @And("^Learner click on myDashboard tab on Profile menu widget$")
    public void learner_click_on_mydashboard_tab_on_profile_menu_widget() throws Throwable {
        profileWidget.clickOnMydashboardTab();
        Thread.sleep(1000);
    }

    @And("^Learner validate lazy loader is showing on screen$")
    public void learner_validate_lazy_loader_is_showing_on_screen() throws Throwable {
        Assert.assertTrue(dashboard.validateLazyLoader());
    }

    @And("^Learner validate the elements are present on dashboard screen$")
    public void learner_validate_the_elements_are_present_on_dashboard_screen() throws Throwable {
    	Assert.assertTrue(dashboard.validateDashboardTab());
    	Assert.assertTrue(dashboard.validateMyApplicationTab());
    	Assert.assertTrue(dashboard.validateProfileIcon());
    	Assert.assertTrue(dashboard.validateTimesProLogo());
    	Assert.assertTrue(dashboard.validateWelcomeBackLabelOnDashboard()); 	    	
    }

    @And("^Learner validate fullname and courses displayed on popular courses Scroller$")
    public void learner_validate_fullname_and_courses_displayed_on_popular_courses_scroller() throws Throwable {
    	Assert.assertTrue(dashboard.getTextOnFullNameOnDashboard().equalsIgnoreCase(GenericUtils.readexcelData(2, 4)));
    	/*
    	Assert.assertTrue(dashboard.getTextOnFirstCoursesWithLoader().equalsIgnoreCase(GenericUtils.readexcelData(10, 2)));
    	Assert.assertTrue(dashboard.getTextOnSecondCoursesWithLoader().equalsIgnoreCase(GenericUtils.readexcelData(12, 2)));
    	Assert.assertTrue(dashboard.getTextOnThirdCoursesWithLoader().equalsIgnoreCase(GenericUtils.readexcelData(11, 2)));  
        */
    }

    @And("^Learner navigate to view profile tab through profile widget$")
    public void learner_navigate_to_view_profile_tab_through_profile_widget() throws Throwable {
        profileWidget.clickOnViewProfileTab();
    }

    @And("^Learner validate the elements visible on view profile screen$")
    public void learner_validate_the_elements_visible_on_view_profile_screen() throws Throwable {
    	Assert.assertTrue(viewProfile.validateAboutMeTextField());
    	Assert.assertTrue(viewProfile.validateBackButton());
    	Assert.assertTrue(viewProfile.validateCalenderIcon());
    	Assert.assertTrue(viewProfile.validateDateOfBirthTextField());
    	Assert.assertTrue(viewProfile.validateDiscardButton());
    	Assert.assertTrue(viewProfile.validateEmailIcon());
    	Assert.assertTrue(viewProfile.validateEmailTextField());
    	Assert.assertTrue(viewProfile.validateFirstNameTextField());
    	Assert.assertTrue(viewProfile.validateFlagIcon());
    	Assert.assertTrue(viewProfile.validateLastNameTextField());
    	Assert.assertTrue(viewProfile.validatePhoneNumberTextField());
    	Assert.assertTrue(viewProfile.validateProfileSticker());
    	Assert.assertTrue(viewProfile.validateRadioButtons());
    	Assert.assertTrue(viewProfile.validateSaveChangesButton());
    	Assert.assertTrue(viewProfile.validateUsernameLabel());
    	Assert.assertTrue(viewProfile.validateVerifiedFieldOnEmailId());
    	Assert.assertTrue(viewProfile.validateVerifyNowButtonOnPhoneNumber());    	
    }

    @And("^Learner validate data fetched on fields like (.+),phone number, first name and last name$")
    public void learner_validate_data_fetched_on_fields_like_phone_number_first_name_and_last_name(String user) throws Throwable {   	
    	Assert.assertTrue(viewProfile.getEmailTextField().equalsIgnoreCase(user));
    	/*String phoneNumber = viewProfile.getPhoneNumberTextField().split(" ")[1];
    	Assert.assertTrue(phoneNumber.contains(GenericUtils.readexcelData(3, 4).substring(1, 5)));
    	Assert.assertTrue(phoneNumber.contains(GenericUtils.readexcelData(3, 4).substring(6, 10)));*/
    	Assert.assertTrue(viewProfile.getDataFromPhoneNumbertextField().contains(GenericUtils.readexcelData(3, 4)));   	
    	String firstName = GenericUtils.readexcelData(2, 4).split(" ")[0];
    	Assert.assertTrue(viewProfile.getDataFromFirstNameTextField().equalsIgnoreCase(firstName));
    	String secondName = GenericUtils.readexcelData(2, 4).split(" ")[1];
    	Assert.assertTrue(viewProfile.getDataFromLastNameTextField().equalsIgnoreCase(secondName));
    }

    @And("^Learner validates \"([^\"]*)\" lable in front of email field$")
    public void learner_validates_something_lable_in_front_of_email_field(String strArg1) throws Throwable {
    	Assert.assertTrue(viewProfile.getVerifiedOnOnEmailId().equalsIgnoreCase(strArg1));
    }

    @And("^Learner validate \"([^\"]*)\" icon shows for indian phone number and international phone number not shows that icon$")
    public void learner_validate_something_icon_shows_for_indian_phone_number_and_international_phone_number_not_shows_that_icon(String strArg1) throws Throwable {
        countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(19, 4));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(19, 4));
        Assert.assertTrue(viewProfile.validateErrorMessageOnPhoneNumber());
        countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(16, 4));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(16, 4));
        Assert.assertTrue(viewProfile.validateVerifyNowButtonOnPhoneNumber());
    }

    @And("^Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button$")
    public void learner_validates_fields_like_first_name_last_namephone_number_dob_and_about_me_should_be_editable_and_clicks_gender_radio_button() throws Throwable {
    	viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(14, 4));
    	viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(15, 4));
    	viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(20, 4));
        viewProfile.fillDataInAboutMeField(GenericUtils.readexcelData(18, 4));
        viewProfile.clickOnRadioButton(GenericUtils.readexcelData(21, 4));
    }

    @And("^Learner click on Save changes$")
    public void learner_click_on_save_changes() throws Throwable {
        viewProfile.clickSaveChangesButton();
        Thread.sleep(3000);
    }

    @And("^Learner validate success message is showing$")
    public void learner_validate_success_message_is_showing() throws Throwable {
        Assert.assertTrue(viewProfile.validateSuccessPopUpForSavedChanges());
    }

    @And("^Learner click on my application tab$")
    public void learner_click_on_my_application_tab() throws Throwable {
        profileWidget.clickOnMyApplicationTab();
    }

    @And("^Learner validate elements visible on my application tab$")
    public void learner_validate_elements_visible_on_my_application_tab() throws Throwable {
    	Assert.assertTrue(myApplication.validateDashboardTab());
    	Assert.assertTrue(myApplication.validateMyApplicationTab());
    	Assert.assertTrue(myApplication.validateProfileIcon());
    	Assert.assertTrue(myApplication.validateTimesProLogo());    	
    }

    @And("^Learner click on change password tab$")
    public void learner_click_on_change_password_tab() throws Throwable {
        profileWidget.clickOnChangePasswordTab();
    }

    @And("^Learner enter old password (.+), set password and confirm password field$")
    public void learner_enter_old_password_set_password_and_confirm_password_field(String pass) throws Throwable {
        changePassWord.enterCurrentPasswordInTextField(pass);
        changePassWord.enterNewPasswordTextField(GenericUtils.readexcelData(27, 4));
        changePassWord.enterConfirmNewPasswordTextField(GenericUtils.readexcelData(27, 4));   
        changePassWord.clickOnUpdateNow();
    }

    @And("^Leaner validate success popup message for changing password$")
    public void leaner_validate_success_popup_message_for_changing_password() throws Throwable {
        Assert.assertTrue(changePassWord.validateSuccessPopUpAfterChangePassword());
    }
    
    @And("^Learner re-enter old password (.+), new password and field$")
    public void learner_reenter_old_password_new_password_and_field(String pass) throws Throwable {
    	landing.clickOnAvtar();
    	profileWidget.clickOnChangePasswordTab();
    	changePassWord.enterCurrentPasswordInTextField(GenericUtils.readexcelData(27, 4));
        changePassWord.enterNewPasswordTextField(pass);
        changePassWord.enterConfirmNewPasswordTextField(pass);
        changePassWord.clickOnUpdateNow();
    	
    }

    @Then("^Learner click on Logout button$")
    public void learner_click_on_logout_button() throws Throwable {
        landing.clickOnAvtar();
        profileWidget.clickOnLogoutTab();
    }
    
    @And("^Learner enter less than eight characters and validate error message$")
    public void learner_enter_less_than_eight_characters_and_validate_error_message() throws Throwable {
        landing.clickOnProceedButtonOnNewUser();
        Assert.assertTrue(landing.validateErrorMessageBelowpassword());
        landing.sendValidDataInPassTextBoxForNewUser(GenericUtils.readexcelData(29, 4));
        Assert.assertTrue(landing.validateErrorMessageBelowpassword());  
    }
    
    @And("^Learner enter invalid otp and validate error message$")
    public void learner_enter_invalid_otp_and_validate_error_message() throws Throwable {
        enterOTP.fillDataInOTPTextbox(GenericUtils.readexcelData(31, 4));
        enterOTP.clickOnContinueButton();
        Assert.assertTrue(enterOTP.validateErrorMessageBelowOTPField());   
    }
    
    @And("^Learner enter less than three charater in fullname field and validate error message below fullname field$")
    public void learner_enter_less_than_three_charater_in_fullname_field_and_validate_error_message_below_fullname_field() throws Throwable {
        onBoarding.fillValidDetailsInFullNameTextBox(GenericUtils.readexcelData(10, 4));
        Assert.assertTrue(onBoarding.validateErrorMessageBelowFullnameOnBoardingPage1());
        Thread.sleep(1000);
        onBoarding.fillValidDetailsInFullNameTextBox(GenericUtils.readexcelData(12, 4));
        Assert.assertTrue(onBoarding.validateErrorMessageBelowFullnameOnBoardingPage1());
    }
    
   
    
    @And("^Learener enter invalid firstname and last name and validate error message$")
    public void learener_enter_invalid_firstname_and_last_name_and_validate_error_message() throws Throwable {
        viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(23, 4));
        viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(24, 4));
        viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(25, 4));
        viewProfile.clickSaveChangesButton();
        Assert.assertTrue(viewProfile.validateErrorMessageBelowFirstName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowLastName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowDOBField());
    }
    
    @Given("^Learner logged in with username: (.+) and password: (.+)$")
    public void user_logged_in_with_username_and_password(String user, String pass) throws Throwable {
        landing.clickLogInButton();
        landing.sendValidDataInUserTextBox(user);
        landing.clickOnContinueButton();
        Thread.sleep(2000);
        landing.sendValidDataInPassTextBox(pass);      
        landing.clickOnContinue1Button();
        Thread.sleep(2000);
        
    }
    
    @Then("^Learner validate that first four countries will be \"([^\"]*)\", \"([^\"]*)\", \"([^\"]*)\"and\"([^\"]*)\"$")
    public void learner_validate_that_first_four_countries_will_be_something_something_somethingandsomething(String strArg1, String strArg2, String strArg3, String strArg4) throws Throwable {

        Assert.assertTrue(internationalUserViaULJ.getFirstCountry().contains(strArg1));
        Assert.assertTrue(internationalUserViaULJ.getSecondCountry().contains(strArg2));
        Assert.assertTrue(internationalUserViaULJ.getThirdCountry().contains(strArg3));
        Assert.assertTrue(internationalUserViaULJ.getFourthCountry().contains(strArg4));

    }
    
    @And("^Learner validates elements present in \"([^\"]*)\" existing login page$")
    public void learner_validates_elements_present_in_something_existing_login_page(String strArg1) throws Throwable {
        Assert.assertTrue(landing.validateYourEmailOrPhoneField());
        Assert.assertTrue(landing.validateEnterPassField());
        Assert.assertTrue(landing.validateContinueButton());
        Assert.assertTrue(landing.validateImageOnLogInScreenWithExistUser());
        Assert.assertTrue(landing.validateKeepMeSignedInButton());
        Assert.assertTrue(landing.validateForgotPassButton());
        Assert.assertTrue(landing.validateWelcomeBackTitleLabel());
        Assert.assertTrue(landing.validateBackIcon());
        Assert.assertTrue(landing.validateYourEmailOrPhoneField());
    }

    @And("^Learner enters password (.+)$")
    public void learner_enters_password(String pass) throws Throwable {
    	landing.sendValidDataInPassTextBox(pass); 
    	Thread.sleep(1000);
        landing.clickOnContinue1Button();
        Thread.sleep(8000);
    }
    
    @And("^Learner validates Primary contact (.+), secondary contact,and Full name for existing user$")
    public void learner_validates_primary_contact_secondary_contactand_full_name_for_existing_user(String user) throws Throwable {
    	Assert.assertTrue(profileWidget.getTextOnNickNameOnProfileWidget().equalsIgnoreCase(GenericUtils.readexcelData(2, 10))); 
    	Assert.assertTrue(profileWidget.getTextOnPrimaryContactDetails().equalsIgnoreCase(user)); 
    	Assert.assertTrue(profileWidget.getTextOnSecondaryContactDetails().contains(GenericUtils.readexcelData(3, 10))); 
    
    }
    
    @And("^Learner validate fullname on dashboard page$")
    public void learner_validate_fullname_on_dashboard_page() throws Throwable {
    	Assert.assertTrue(dashboard.getTextOnFullNameOnDashboard().equalsIgnoreCase(GenericUtils.readexcelData(2, 10)));
    	
    }
    
    @And("^Learner validate data fetched on fields like (.+),phone number, first name and last name for existing user$")
    public void learner_validate_data_fetched_on_fields_like_phone_number_first_name_and_last_name_for_existing_user(String user) throws Throwable {
    	Assert.assertTrue(viewProfile.getEmailTextField().equalsIgnoreCase(user));
    	Assert.assertTrue(viewProfile.getDataFromPhoneNumbertextField().contains(GenericUtils.readexcelData(3, 10)));   	
    	String firstName = GenericUtils.readexcelData(2, 10).split(" ")[0];
    	Assert.assertTrue(viewProfile.getDataFromFirstNameTextField().equalsIgnoreCase(firstName));
    	String secondName = GenericUtils.readexcelData(2, 10).split(" ")[1];
    	Assert.assertTrue(viewProfile.getDataFromLastNameTextField().equalsIgnoreCase(secondName));
    }
    @And("^Learner validate \"([^\"]*)\" icon shows for indian phone number and international phone number not shows that icon for existing user$")
    public void learner_validate_something_icon_shows_for_indian_phone_number_and_international_phone_number_not_shows_that_icon_for_existing_user(String strArg1) throws Throwable {
    	countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(19, 10));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(19, 10));
        Assert.assertTrue(viewProfile.validateErrorMessageOnPhoneNumber());
        countryCode.clickOnCountryFlagIcon();
        internationalUserViaULJ.sendDataInSearchFieldInDropdown(GenericUtils.readexcelData(16, 10));
        internationalUserViaULJ.selectCountryFromDropdown(GenericUtils.readexcelData(16, 10));
        Assert.assertTrue(viewProfile.validateVerifyNowButtonOnPhoneNumber());
    }
    
    @And("^Learener enter invalid firstname and last name and validate error message for existing user$")
    public void learener_enter_invalid_firstname_and_last_name_and_validate_error_message_for_existing_user() throws Throwable {
    	viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(23, 10));
        viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(24, 10));
        viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(25, 10));
        viewProfile.clickSaveChangesButton();
        Assert.assertTrue(viewProfile.validateErrorMessageBelowFirstName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowLastName());
        Assert.assertTrue(viewProfile.validateErrorMessageBelowDOBField());
    }
    
    @And("^Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button for existing user$")
    public void learner_validates_fields_like_first_name_last_namephone_number_dob_and_about_me_should_be_editable_and_clicks_gender_radio_button_for_existing_user() throws Throwable {
    	viewProfile.fillDataInFirstnameField(GenericUtils.readexcelData(14, 10));
    	viewProfile.fillDataInLastnameField(GenericUtils.readexcelData(15, 10));
    	viewProfile.fillDataInCalenderField(GenericUtils.readexcelData(20, 10));
        viewProfile.fillDataInAboutMeField(GenericUtils.readexcelData(18, 10));
        viewProfile.clickOnRadioButton(GenericUtils.readexcelData(21, 10));
    }
    
    @And("^Learner enter old password (.+), set password and confirm password field for existing user$")
    public void learner_enter_old_password_set_password_and_confirm_password_field_for_existing_user(String pass) throws Throwable {
    	changePassWord.enterCurrentPasswordInTextField(pass);
        changePassWord.enterNewPasswordTextField(GenericUtils.readexcelData(27, 10));
        changePassWord.enterConfirmNewPasswordTextField(GenericUtils.readexcelData(27, 10));   
        changePassWord.clickOnUpdateNow();
    }
    
    @And("^Learner re-enter old password (.+), new password and field for existing user$")
    public void learner_reenter_old_password_new_password_and_field_for_existing_user(String pass) throws Throwable {
    	landing.clickOnAvtar();
    	profileWidget.clickOnChangePasswordTab();
    	changePassWord.enterCurrentPasswordInTextField(GenericUtils.readexcelData(27, 10));
        changePassWord.enterNewPasswordTextField(pass);
        changePassWord.enterConfirmNewPasswordTextField(pass);
        changePassWord.clickOnUpdateNow();
    }
    
}
