Feature: Login Successfully

Scenario: Login with valid credentials
Given user is in Login page
When user enters valid "priyankanadumani96@gmail.com" in emailID field
And enters valid password "Priya@56" in the password field
And enters Login button
Then user login successfully

Scenario: Login with Invalid credentials
Given user is in Login page
When user enters Invalid emailID "priyanadumani96@gmail.com" in the emaildID filed
And enters valid password "Priya@56" in the password field
And enters Login button
Then user get warning "Warning: No match for E-Mail Address and/or Password" message

Scenario: Login with empty credentials
Given user is in Login page
When user not entered emailID in the emailID field
And user not enters password in the password field
And enters Login button
Then user get warning "Warning: No match for E-Mail Address and/or Password" message

