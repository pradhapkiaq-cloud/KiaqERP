Feature: User Login The Application

Scenario Outline: User SuccessFully Login The Application

Given User Successfully Launch The Application
When User Enters The Valid UserName "<UserName>"
And User Enters The valid Password "<Password>"
And user Click The Login Button
Then User Successfully Logged in The Application
  
  Examples:
|           UserName             |       Password        |
|     partlytech@gmail.com       |      Partly@123       |