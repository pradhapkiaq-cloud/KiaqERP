Feature: User Validating DashBoard Page

Scenario Outline:  User SuccessFully Login The Application

Given User Successfully Launch The Application
When User Enters The Valid UserName "<UserName>"
And User Enters The valid Password "<Password>"
And user Click The Login Button
Then User Successfully Logged in The Application
  
  Examples:
|           UserName            |       Password        |
|     partlytech@gmail.com      |      Partly@123       |

Scenario: User Successfully validating The Dashboard Page

Given User Clicks The Dashboard Button
Then User Validates The Dashboard Welcome Message


Scenario: User Selects  Date Range Button on the dashboard Page

Given User Clicks The Select Date Range Button
When User Selects The From Date and To Date
And  User validates The Selected Date range is Diplayed
And user verify the Quick analyze wit AI Banner is Displayed
And user click the start insight button

Scenario: verify Dashboard page summary cards

Given user verify the total revenue on dashboard summary cards
When  user verify the recivables on dashboard summary cards
And user verify the payment recived on dashboard summary cards
Then user verify the net profit on dashboard summary cards

Scenario: user select a timeframe from the dropdown

Given user clicks the timeframe dropdown on the dashboard page
When user selects timeframe value from the TimeFrame
And user checks the selected value is displayed or not

Scenario: user validates the earning 





















