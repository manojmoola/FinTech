package com.manoj.fintech.tests;

import com.manoj.fintech.factory.DriverFactory;
import com.manoj.fintech.pages.NavigationPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class NavigationTest {

    private WebDriver driver;
    private NavigationPage nav;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        nav = new NavigationPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @Test
    public void openNewAccount() {
        nav.goToOpenNewAccount();
        Assert.assertEquals(nav.getHeader(), "Open New Account");
    }

    @Test
    public void accountsOverview() {
        nav.goToAccountsOverview();
        Assert.assertEquals(nav.getHeader(), "Accounts Overview");
    }

    @Test
    public void transferFunds() {
        nav.goToTransferFunds();
        Assert.assertEquals(nav.getHeader(), "Transfer Funds");
    }

    @Test
    public void billPay() {
        nav.goToBillPay();
        Assert.assertEquals(nav.getHeader(), "Bill Payment Service");
    }

    @Test
    public void findTransactions() {
        nav.goToFindTransactions();
        Assert.assertEquals(nav.getHeader(), "Find Transactions");
    }

    @Test
    public void updateContactInfo() {
        nav.goToUpdateContactInfo();
        Assert.assertEquals(nav.getHeader(), "Update Profile");
    }

    @Test
    public void requestLoan() {
        nav.goToRequestLoan();
        Assert.assertEquals(nav.getHeader(), "Apply for a Loan");
    }

    @Test
    public void logout() {
        nav.logout();
        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed());
    }
}
