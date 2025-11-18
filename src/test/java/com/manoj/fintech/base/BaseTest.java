package com.manoj.fintech.base;

import com.manoj.fintech.factory.DriverFactory;
import com.manoj.fintech.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.*;




import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = DriverFactory.initDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Perform Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("john");
        loginPage.enterPassword("demo");
        loginPage.clickLogin();

        // Wait for Accounts Overview page
        wait.until(
                ExpectedConditions.titleContains("ParaBank")
        );

        // Wait until account table is visible
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        org.openqa.selenium.By.id("accountTable")
                )
        );
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
