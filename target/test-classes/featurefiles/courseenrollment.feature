Feature:courseenrollment
#Description:
@smoke
Scenario:
Given user in the courseenrollment form
When user insert fname
And user insert lname
And user insert phnumber
And user inert address
And  user insert city
And user insert state
And user inert   zip
And user insert country
And user insert email
And user inert pass
And  user insert cpass
And user insert selectcourse
And user chick the  checkbox
And  user click on clickenroll
Then user enroll succefully