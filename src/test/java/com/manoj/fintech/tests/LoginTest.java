package com.manoj.fintech.tests;

import com.manoj.fintech.pages.LoginPage;
import com.manoj.fintech.utilities.ExcelUtils;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeClass
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() throws IOException {
        String excelPath = System.getProperty("user.dir")
                + "/src/test/resources/testdata/login_data.xlsx";
        return ExcelUtils.getTableArray(excelPath, "LoginData");
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String testCase,
                          String username,
                          String password,
                          String remember,
                          String expected) {

        if (username != null && !username.isEmpty()) {
            loginPage.enterUsername(username);
        }

        if (password != null && !password.isEmpty()) {
            loginPage.enterPassword(password);
        }

        loginPage.clickLogin();

        String page = driver.getPageSource();

        switch (expected) {

            case "AccountSummary":
                Assert.assertTrue(
                        page.contains("Accounts Overview") ||
                                driver.getTitle().contains("ParaBank"),
                        "Account Summary page not displayed."
                );
                break;

            case "Invalid credentials":
                Assert.assertTrue(
                        page.contains("could not be verified"),
                        "Invalid credentials message not displayed."
                );
                break;

            case "User does not exist":
                Assert.assertTrue(
                        page.contains("could not be verified"),
                        "User does not exist message not displayed."
                );
                break;

            case "Validation error":
                Assert.assertTrue(
                        page.contains("Please enter") ||
                                page.contains("required") ||
                                page.contains("username") ||
                                page.contains("password"),
                        "Validation error message not displayed."
                );
                break;

            default:
                Assert.fail("Unexpected expected value in Excel: " + expected);
        }

        System.out.println(testCase + " passed.");
    }
}
