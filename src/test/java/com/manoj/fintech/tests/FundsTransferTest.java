package com.manoj.fintech.tests;

import com.manoj.fintech.factory.DriverFactory;
import com.manoj.fintech.pages.FundsTransferPage;
import com.manoj.fintech.utilities.ExcelUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class FundsTransferTest {

    private WebDriver driver;
    private FundsTransferPage ft;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        login("john", "demo");

        driver.findElement(By.linkText("Transfer Funds")).click();
        ft = new FundsTransferPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    // Login reusable method
    private void login(String username, String password) {
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("input[value='Log In']")).click();
    }

    @DataProvider(name = "TransferData")
    public Object[][] getTransferData() {
        return ExcelUtils.getData(
                "src/test/resources/testdata/FundsTransferData.xlsx",
                "TransferData"
        );
    }

    @Test(dataProvider = "TransferData")
    public void testFundsTransfer(String fromAcc, String toAcc, String amount, String expectedMessage) {

        ft.doTransfer(fromAcc, toAcc, amount);

        String actualMsg = ft.getMessage().trim();

        Assert.assertTrue(
                actualMsg.contains(expectedMessage),
                "Validation failed.\nExpected: " + expectedMessage + "\nActual: " + actualMsg
        );
    }
}
