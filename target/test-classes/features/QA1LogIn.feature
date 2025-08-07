Feature: ULJ LogIn Flow with Registerd user

@existUserLogIn @reggTest @test1 @LogIn
Scenario Outline: LogIn journey of Registered user with eamilId
Given Learner is on landing page
And Learner enter in LogIn page
When Learner enters <user> and pass <pass>
Then validate the profile icon is displaying and Success message will popsUp
And Learner can validate username of <user> and displayed on profile icon should be same

Examples:
|           user           |   pass    |
| demotester01@yopmail.com | Pass@1234 |


@googleLogIn @reggTest @test2 @LogIn
Scenario Outline: LogIn journey of Registered user with gmail account
Given Learner is on landing page
And Learner enter in LogIn page
When Learner click on google login 
And Learner enter username <Gmail> and password <pass>
Then validate the profile icon is visible
And Learner can validate username displayed on profile icon

Examples:
|      Gmail            |    pass   |  
| k.ccc81418@gmail.com  | Pass@4321 | 

@existUserLogIn @reggTest @test21 @LogIn
Scenario Outline: LogIn journey of Registered user with phone number
Given Learner is on landing page
And Learner enter in LogIn page
When Learner enters <phone> and pass <pass>
Then validate the profile icon is displaying and Success message will popsUp
And Learner can validate phone number <phone> and displayed on profile icon should be same

Examples:
|   phone    |   pass   |
| 9403080677 | 11111111 |

@existUserLogIn @reggTest @test22 @LogIn
Scenario Outline: Secodary contact details and nickname validate Registered user with eamilId
Given Learner is on landing page
And Learner enter in LogIn page
When Learner enters <user> and pass <pass>
Then validate the profile icon is displaying and Success message will popsUp
And learner click on Profile Icon
And Learner can validate secondary contact detail like <nickname>, <phone/email> displayed on profile icon should be same

Examples:
|        user              |   pass    | phone/email | nickname  |
| demotester01@yopmail.com | Pass@1234 | 8000000008  | QA Tester |


@existUserLogIn @reggTest @test23 @LogIn
Scenario Outline: Secodary contact details and nickname validate Registered user with phone number
Given Learner is on landing page
And Learner enter in LogIn page
When Learner enters <user> and pass <pass>
Then validate the profile icon is displaying and Success message will popsUp
And learner click on Profile Icon
And Learner can validate secondary as mail contact detail like <nickname>, <phone/email> displayed on profile icon should be same

Examples:
|    user    |   pass   |    phone/email    | nickname  |
| 9403080677 | 11111111 | am03@yopmail.com  | Demi User |

@reggTest @test00 @LogIn
Scenario Outline: LogIn journey of non Registered user with eamilId
Given Learner is on landing page
And Learner enter in LogIn page
When Learner enters1 <user> and pass <pass>
Then Learner can validate onboariding page title 

Examples:
|        user         |   pass    | 
| testdemo17@mail7.io | Pass@1234 |