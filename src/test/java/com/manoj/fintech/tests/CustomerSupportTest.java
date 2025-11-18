package com.manoj.fintech.tests;

import com.manoj.fintech.factory.DriverFactory;
import com.manoj.fintech.pages.CustomerSupportPage;
import com.manoj.fintech.utilities.ExcelUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class CustomerSupportTest {

    private WebDriver driver;
    private CustomerSupportPage cs;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        driver.findElement(By.linkText("Customer Care")).click();

        cs = new CustomerSupportPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @DataProvider(name = "SupportData")
    public Object[][] supportData() {
        return ExcelUtils.getData(
                "src/test/resources/testdata/CustomerSupportData.xlsx",
                "SupportData"
        );
    }

    @Test(dataProvider = "SupportData")
    public void testSupportForm(String category, String subject, String message, String expectedText) {

        cs.submitSupportTicket(category, subject, message);

        String actual = cs.getResponseMessage();

        Assert.assertTrue(actual.contains(expectedText),
                "Expected: " + expectedText + " but got: " + actual);
    }
}
