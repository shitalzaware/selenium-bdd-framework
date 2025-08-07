Feature: ULJ LogIn Flow with Registration and verfication of onboarding pages,dashboard,myapplication tab, Profile widget and their features like view profile, change paasword 

@ULJLoginWithEmailId
Scenario Outline: LogIn journey of non Registered user with emailId
Given Learner is on home page
And Learner click on login button
And Learner validate elements on LogIn page
When Learner enters username <user>
And Learner validates elements present on "Join TimesPro" login page 
And Learner enter less than eight characters and validate error message
And Learner set new password <pass>
And Learner validates elements visible on "Verify OTP" screen
And Learner enter invalid otp and validate error message 
And Learner Enter OTP From mail fetched from <user> mailId
And Learner validates "Tell us more about you" Onbording page and element present on it
And Learner enter less than three charater in fullname field and validate error message below fullname field
And Learner click to country flag
And Learner validate that first four countries in dropdown will be "India", "United States", "United Kingdom"and"United Arab Emirates"
And Learner select country flag
And Learner fills the users personal details on first onboarding page
And Learner will validate the profile icon is displaying and Success message will popsUp having <user>
And Learner clicks on Profile Icon Avtar
And Learner validates Primary contact <user>, secondary contact,and Full name
And Learner validates verify now button is showing on profile widget
And Learner click on myDashboard tab on Profile menu widget
And Learner validate lazy loader is showing on screen
And Learner validate the elements are present on dashboard screen
And Learner validate fullname and courses displayed on popular courses Scroller
And Learner clicks on Profile Icon Avtar
And Learner navigate to view profile tab through profile widget
And Learner validate the elements visible on view profile screen
And Learner validate data fetched on fields like <user>,phone number, first name and last name
And Learner validates "verified" lable in front of email field
And Learner validate "Verify now" icon shows for indian phone number and international phone number not shows that icon 
And Learner click to country flag
And Learner validate that first four countries will be "India", "United States", "United Kingdom"and"United Arab Emirates"
And Learener enter invalid firstname and last name and validate error message
And Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button
And Learner click on Save changes
And Learner validate success message is showing
And Learner clicks on Profile Icon Avtar
And Learner click on my application tab
And Learner validate lazy loader is showing on screen   
And Learner validate elements visible on my application tab
And Learner clicks on Profile Icon Avtar
And Learner click on change password tab
And Learner enter old password <pass>, set password and confirm password field  
And Leaner validate success popup message for changing password
And Learner re-enter old password <pass>, new password and field 
And Leaner validate success popup message for changing password
And Learner clicks on Profile Icon Avtar
Then Learner click on Logout button

Examples:
|        user         |   pass    |
| qatimes05@mail7.io  | Pass@1234 |


@ULJLoginWithRegisteredEmailId
Scenario Outline: LogIn journey of Registered user
Given Learner click on login button
And Learner validate elements on LogIn page
When Learner enters username <user>
And Learner validates elements present in "Welcome back" existing login page
And Learner enters password <pass>
And Learner clicks on Profile Icon Avtar
And Learner validates Primary contact <user>, secondary contact,and Full name for existing user
And Learner validates verify now button is showing on profile widget
And Learner click on myDashboard tab on Profile menu widget
And Learner validate lazy loader is showing on screen
And Learner validate the elements are present on dashboard screen
And Learner validate fullname on dashboard page
And Learner clicks on Profile Icon Avtar
And Learner navigate to view profile tab through profile widget
And Learner validate the elements visible on view profile screen
And Learner validate data fetched on fields like <user>,phone number, first name and last name for existing user
And Learner validates "verified" lable in front of email field
And Learner validate "Verify now" icon shows for indian phone number and international phone number not shows that icon for existing user
And Learner click to country flag
And Learner validate that first four countries will be "India", "United States", "United Kingdom"and"United Arab Emirates"
And Learener enter invalid firstname and last name and validate error message for existing user
And Learner validates fields like First name, Last name,Phone number, dob and About me should be editable and clicks gender radio button for existing user
And Learner click on Save changes
And Learner validate success message is showing
And Learner clicks on Profile Icon Avtar
And Learner click on my application tab
And Learner validate lazy loader is showing on screen   
And Learner validate elements visible on my application tab
And Learner clicks on Profile Icon Avtar
And Learner click on change password tab
And Learner enter old password <pass>, set password and confirm password field for existing user
And Leaner validate success popup message for changing password
And Learner re-enter old password <pass>, new password and field for existing user
And Leaner validate success popup message for changing password
And Learner clicks on Profile Icon Avtar
Then Learner click on Logout button

Examples:
|        user         |   pass    |
| testdemo00@mail7.io | Pass@1234 |
