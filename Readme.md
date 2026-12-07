# Task description 

Login Flow Focus: Different login scenarios
Launch URL: https://www.saucedemo.com

## **UC-1: Login/Logout flow under valid user:** 
- Happy path Login: standard_user
- Verify user can log in and see inventory
- Click menu 4 Log Out
- Verify login page is displayed
## **UC-2: Login under locked out user:** 
- Error handling 
- Login: locked_out_user 
- Verify error: "Epic sadface: Sorry, this user has been locked out:'
## **UC-3: Empty login test:** 
- Verifying the application correctly handles empty login field case
- Username: empty; Password: any
- Click Login
- Verify error: "Epic sadface: Username is required"
## **UC-4: Empty password test:**
- Verifying the application correctly handles empty password field case 
- Username: standard_user; Password: empty 
- Click Login
- Verify error: "Epic sadface: Password is required"
## **UC-5: Invalid credentials test:**
- Verifying the application doesn't accept wrong combination of user name and password:
- Enter invalid username/password 
- Click Login 
- Verify error: "Epic sadface: Username and password do not match any user in this service" 

## Technical Requirements: 
- Tools: Selenium WebDriver
- Browsers: Chrome, Firefox (parallel)
- Pattern: POM
- Locators: CSS, XPath
- Reporting: Generate an Allure Report (or similar HTML report) for the test run 

## Project structure
```
src/test/java/com/epam/ta/
  driver/   DriverFactory.java
  model/    User.java
  page/     AbstractPage.java, LoginPage.java, InventoryPage.java
  service/  TestDataReader.java, UserCreator.java
  test/     CommonConditions.java, FinalTask.java
  util/     StringUtils.java, TestListener.java
src/test/resources/
  testng.xml          # Chrome + Firefox (parallel)
  testng-chrome.xml   # Chrome only
```

## How to run
Requires JDK 17+ and Maven. Chrome/Firefox must be installed for the selected browser.

```bash
# Chrome + Firefox in parallel (default suite)
mvn clean test

# Chrome only
mvn clean test -DsuiteXmlFile=src/test/resources/testng-chrome.xml
```

If needed, point Maven to JDK 17 explicitly:
```bat
set JAVA_HOME=C:\path\to\jdk-17.0.6
mvn clean test -DsuiteXmlFile=src/test/resources/testng-chrome.xml
```

## Reports / artifacts
- Surefire/TestNG reports: `target/surefire-reports/`
- Allure results (raw): `target/allure-results/`
- Failure screenshots (TestListener): `target/screenshots/`

### Allure report
After running tests, generate/serve the Allure HTML report:
```bash
# serve report locally
mvn allure:serve

# or generate static report
mvn allure:report
```
The generated static report is placed under `target/site/allure-maven-plugin/`.
