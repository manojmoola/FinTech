package com.manoj.fintech.tests;

import com.manoj.fintech.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class UIElementsTest {

    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @Test
    public void loginFormUI() {
        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("input[value='Log In']")).isDisplayed());
    }

    @Test
    public void logoVisible() {
        Assert.assertTrue(driver.findElement(By.className("logo")).isDisplayed());
    }

    @Test
    public void sidebarMenuVisible() {
        String[] menus = {
                "Open New Account",
                "Accounts Overview",
                "Transfer Funds",
                "Bill Pay",
                "Find Transactions",
                "Update Contact Info",
                "Request Loan"
        };

        for (String menu : menus) {
            Assert.assertTrue(driver.findElement(By.linkText(menu)).isDisplayed(),
                    "Menu not visible: " + menu);
        }
    }

    @Test
    public void footerLinksVisible() {
        Assert.assertTrue(driver.findElement(By.linkText("About Us")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Services")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Products")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Locations")).isDisplayed());
    }
}
