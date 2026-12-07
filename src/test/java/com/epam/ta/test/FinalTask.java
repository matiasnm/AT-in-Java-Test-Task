package com.epam.ta.test;

import com.epam.ta.model.User;
import com.epam.ta.page.InventoryPage;
import com.epam.ta.page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FinalTask extends CommonConditions {

    private static final String PASSWORD = "secret_sauce";

    @Test(description = "UC-1 Login/Logout flow under valid user")
    public void loginLogoutFlowUnderValidUser()
    {
        InventoryPage inventoryPage = new LoginPage(driver)
                .openPage()
                .login(new User("standard_user", PASSWORD));
        Assert.assertTrue(inventoryPage.isInventoryDisplayed(), "Inventory page was not displayed");
        LoginPage afterLogout = inventoryPage.logout();
        Assert.assertTrue(afterLogout.isLoginPageDisplayed(), "Login page was not displayed after logout");
    }

    @Test(description = "UC-2 Login under locked out user")
    public void loginUnderLockedOutUser()
    {
        LoginPage loginPage = new LoginPage(driver)
                .openPage()
                .loginExpectingError(new User("locked_out_user", PASSWORD));
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(description = "UC-3 Empty login test")
    public void emptyLoginTest()
    {
        LoginPage loginPage = new LoginPage(driver)
                .openPage()
                .loginExpectingError(new User("", PASSWORD));
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username is required");
    }

    @Test(description = "UC-4 Empty password test")
    public void emptyPasswordTest()
    {
        LoginPage loginPage = new LoginPage(driver)
                .openPage()
                .loginExpectingError(new User("standard_user", ""));
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Password is required");
    }

    @Test(description = "UC-5 Invalid credentials test")
    public void invalidCredentialsTest()
    {
        LoginPage loginPage = new LoginPage(driver)
                .openPage()
                .loginExpectingError(new User("invalid_user", "wrong_password"));
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }
}
