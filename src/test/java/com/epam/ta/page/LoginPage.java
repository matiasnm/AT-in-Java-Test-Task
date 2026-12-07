package com.epam.ta.page;

import com.epam.ta.model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends AbstractPage
{
	private final Logger logger = LogManager.getRootLogger();
	private final String PAGE_URL = "https://www.saucedemo.com/";

	@FindBy(id = "user-name")
	private WebElement inputLogin;

	@FindBy(id = "password")
	private WebElement inputPassword;

	@FindBy(id = "login-button")
	private WebElement buttonSubmit;

	@FindBy(xpath = "//h3[@data-test='error']")
	private WebElement errorMessage;

	public LoginPage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(this.driver, this);
	}

	@Override
	public LoginPage openPage()
	{
		driver.navigate().to(PAGE_URL);
		logger.info("Login page opened");
		return this;
	}

	public InventoryPage login(User user)
	{
		inputLogin.clear();
		inputLogin.sendKeys(user.getUsername());
		inputPassword.clear();
		inputPassword.sendKeys(user.getPassword());
		buttonSubmit.click();
		logger.info("Login performed");
		return new InventoryPage(driver);
	}

	public LoginPage loginExpectingError(User user)
	{
		inputLogin.clear();
		inputLogin.sendKeys(user.getUsername());
		inputPassword.clear();
		inputPassword.sendKeys(user.getPassword());
		buttonSubmit.click();
		logger.info("Login performed expecting error");
		return this;
	}

	public String getErrorMessage()
	{
		return new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS))
				.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
	}

	public boolean isLoginPageDisplayed()
	{
		return new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS))
				.until(ExpectedConditions.visibilityOf(buttonSubmit)).isDisplayed();
	}
}
