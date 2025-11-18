package com.manoj.fintech.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AccountSummaryPage {

    private WebDriver driver;

    // All account number links on summary page
    @FindBy(xpath = "//table[@id='accountTable']//a")
    private List<WebElement> accountLinks;

    @FindBy(id = "accountId")
    private WebElement accountId;

    @FindBy(xpath = "//td[contains(text(),'Balance')]/following-sibling::td")
    private WebElement balance;

    // Works for both "Transactions" and "Transaction History"
    @FindBy(xpath = "//a[contains(text(),'Transaction')]")
    private WebElement transactionHistoryLink;

    public AccountSummaryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Check if Account Summary table is visible
    public boolean isAccountTableVisible() {
        try {
            return driver.findElement(By.id("accountTable")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Check if any accounts exist in table
    public boolean hasAccounts() {
        return accountLinks != null && accountLinks.size() > 0;
    }

    // Open first account
    public void openFirstAccount() {
        if (!hasAccounts()) {
            throw new RuntimeException("No accounts available to open.");
        }
        accountLinks.get(0).click();
    }

    // Open second account
    public void openSecondAccount() {
        if (accountLinks.size() < 2) {
            throw new RuntimeException("Less than two accounts available.");
        }
        accountLinks.get(1).click();
    }

    public String getAccountId() {
        return accountId.getText().trim();
    }

    public String getBalance() {
        return balance.getText().trim();
    }

    public void openTransactionHistory() {
        transactionHistoryLink.click();
    }
}
