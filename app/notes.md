## How to Read the Patch Note Version

Example: **04.03.19.37**

**Format:**
`DD.MM.HH.MM`

* **First two numbers (04.03)** → represent **Day.Month**
* **Last two numbers (19.37)** → represent **Hour.Minute**

### Combined meaning

**04.03.19.37** → **Patch notes on 3 April at 19:37**

## Patch Note 04.02.07.50 : 
- Init commit
- added login and sign up feature
- havent added forgot password feature due to not knowing how to send otp via email / phone. Will add one in the future

## Patch Note 04.02.09.49 : 
- added DTO for Login Response
- changed logic for checking in Controller
- added error handling for empty input fields not just a generic one

## Patch Note 04.02.13.19 : 
- Fixed a logic flaw where the function to execute from login service is called first before the input validation
- Refactored LoginController return type to use LoginResponse 
- Added a static function to construct a success return with message
- Reminder to change the Toast to a snackbar
- Started work on ServiceResponse for dto purposes.

## Patch Note 04.03.13.54 : 
- Finished refactoring LoginService to use ServiceResponse when passing a data to LoginController
- Changed input border background to dark blue instead of white
- Added a Logo / imageview on sign up and login page.
- Fixed right and left margin on sign up page by literally just adding a div like on the xml structure

## Patch Note 04.03.19.37 : 
- Added username and password validation in user service
- Removed uneccessary comments in some part of the code
- Refactored some repeated checking logic to a point to a single function on login service
- Note to self to add an Enum for error message for a consistent message