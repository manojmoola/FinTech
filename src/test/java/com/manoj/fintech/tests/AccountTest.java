package com.manoj.fintech.tests;

import com.manoj.fintech.factory.DriverFactory;

import com.manoj.fintech.pages.AccountSummaryPage;
import com.manoj.fintech.pages.TransactionHistoryPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class AccountTest {

    private WebDriver driver;
    private AccountSummaryPage accountSummaryPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.initDriver();

        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        // Initialize page
        accountSummaryPage = new AccountSummaryPage(driver);

        // Wait for table
        try { Thread.sleep(2000); } catch (Exception e) {}

        // Check if table is visible
        Assert.assertTrue(accountSummaryPage.isAccountTableVisible(),
                "Account Summary table is not visible.");

        Assert.assertTrue(accountSummaryPage.hasAccounts(),
                "No accounts found after login.");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    // 1. Verify account summary loads
    @Test
    public void testAccountSummaryLoads() {
        Assert.assertTrue(accountSummaryPage.hasAccounts(), "No accounts present.");
    }

    // 2. Verify account ID is shown after opening the first account
    @Test
    public void testAccountDetails() {
        accountSummaryPage.openFirstAccount();
        Assert.assertFalse(accountSummaryPage.getAccountId().isEmpty(), "Account ID is empty.");
    }

    // 3. Verify account ID stays consistent after refresh
    @Test
    public void testAccountIdConsistency() {
        accountSummaryPage.openFirstAccount();
        String id1 = accountSummaryPage.getAccountId();
        driver.navigate().refresh();
        String id2 = accountSummaryPage.getAccountId();

        Assert.assertEquals(id1, id2, "Account ID changed after refresh.");
    }

    // 4. Verify transaction history opens and has rows
    @Test
    public void testTransactionHistory() {
        accountSummaryPage.openFirstAccount();
        accountSummaryPage.openTransactionHistory();

        TransactionHistoryPage th = new TransactionHistoryPage(driver);
        Assert.assertTrue(th.getTransactionCount() > 0, "Transaction history is empty.");
    }

    // 5. Verify transaction column headers exist
    @Test
    public void testTransactionColumns() {
        accountSummaryPage.openFirstAccount();
        accountSummaryPage.openTransactionHistory();

        TransactionHistoryPage th = new TransactionHistoryPage(driver);
        Assert.assertTrue(th.hasValidColumns(), "Transaction table columns are missing.");
    }
}
