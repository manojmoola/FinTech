package com.manoj.fintech.tests;

import com.manoj.fintech.factory.DriverFactory;
import com.manoj.fintech.pages.LoanRequestPage;
import com.manoj.fintech.utilities.ExcelUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoanRequestTest {

    private WebDriver driver;
    private LoanRequestPage loan;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        driver.findElement(By.linkText("Request Loan")).click();

        loan = new LoanRequestPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @DataProvider(name = "LoanData")
    public Object[][] loanData() {
        return ExcelUtils.getData(
                "src/test/resources/testdata/LoanRequestData.xlsx",
                "LoanData"
        );
    }

    @Test(dataProvider = "LoanData")
    public void testLoanRequest(String amount, String down, String expectedMessage) {

        loan.applyLoan(amount, down);
        String actual = loan.getResultMessage();

        Assert.assertTrue(
                actual.contains(expectedMessage),
                "Validation Failed\nExpected: " + expectedMessage + "\nActual: " + actual
        );
    }
}
