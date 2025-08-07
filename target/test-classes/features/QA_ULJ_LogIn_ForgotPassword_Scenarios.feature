Feature: ULJ LogIn journey of non Registered user with forget password screen

@ULJ_unverified_Login_closeOTP_again_Login
Scenario Outline: LogIn journey of non Registered user with emailId not enter valid otp and enter valid otp on forget password screen
Given Learner is on home page
And Learner click on login button
When Learner enters username <user>
And Learner set new password <pass>
And Learner close otp screeen
And Learner click on login button
And learner again enter <user> in username
And Learner enter second new password
And Learner switch to mail box and enter <user> and get otp
And Learner enter valid otp number
Then Learner validate error message below password field
And Learner enter valid first password <pass> and validate on boarding pages

Examples:

|            user           |   pass    |
| qaqaqatimes27@yopmail.com | Pass@1234 |


@ULJ_unverified_Login_ForgotPassword_with_SetPassword
Scenario Outline: LogIn journey of non Registered user with emailId not enter valid otp and enter valid otp on forget password screen
Given Learner is on home page
And Learner click on login button
When Learner enters username <user>
And Learner set new password <pass>
And Learner close otp screeen
And Learner click on login button
And learner again enter <user> in username
And Learner enter second new password
And Learner switch to mail box and enter <user> and get otp
And Learner enter valid otp number
Then Learner validate error message below password field
And Learner enter to forgot password and enter otp to reset password
And Learner switch again to mail box and again enter <user> and get otp
And Learner enter valid otp number to reset password
And Learner navigated to Reset password screen and enter New password
And Laearner validate the success message of changed password

Examples:
 
|            user           |   pass    |
| qaqatimes19@yopmail.com   | Pass@1234 |

