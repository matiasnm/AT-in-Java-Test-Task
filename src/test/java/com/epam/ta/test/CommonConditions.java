package com.epam.ta.test;

import com.epam.ta.driver.DriverFactory;
import com.epam.ta.util.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@Listeners({TestListener.class})
public class CommonConditions {

    protected WebDriver driver;

    @BeforeMethod()
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser)
    {
        driver = DriverFactory.createDriver(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser()
    {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver()
    {
        return driver;
    }
}
