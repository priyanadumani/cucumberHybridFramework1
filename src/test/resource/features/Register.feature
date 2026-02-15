
Feature: User register successfully

Scenario: Register with valid credentials
Given user is in Register page
When user enter the below details
| firstName | Priyanka |
| lastName  | Nadumani |
| Email | priyankanad@gmail.com |
| telephone | 9876543210 |
| password | Priya@56 |
| confirmPassword | Priya@56 |
And user enters continue button 
Then user successfully registered 


Scenario:Search with empty credentials
Given user is in Register page
When user not enters the below details
| firstName |  |
| lastName  |  |
| Email |  |
| telephone |  |
| password |  |
| confirmPassword |  |
And user enters continue button
Then user get warning {String} messages
