package com.epam.ta.page;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage extends AbstractPage
{
	private final Logger logger = LogManager.getRootLogger();
	private final String PAGE_URL = "https://www.saucedemo.com/inventory.html";

	@FindBy(id = "inventory_container")
	private WebElement inventoryContainer;

	@FindBy(id = "react-burger-menu-btn")
	private WebElement buttonMenu;

	@FindBy(id = "logout_sidebar_link")
	private WebElement linkLogout;

	public InventoryPage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(this.driver, this);
	}

	@Override
	public InventoryPage openPage()
	{
		driver.navigate().to(PAGE_URL);
		return this;
	}

	public boolean isInventoryDisplayed()
	{
		return new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS))
				.until(ExpectedConditions.visibilityOf(inventoryContainer)).isDisplayed();
	}

	public LoginPage logout()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
		wait.until(ExpectedConditions.elementToBeClickable(buttonMenu)).click();
		wait.until(ExpectedConditions.elementToBeClickable(linkLogout)).click();
		wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
		logger.info("Logout performed");
		return new LoginPage(driver);
	}
}
