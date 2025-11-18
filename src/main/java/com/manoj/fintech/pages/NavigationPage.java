package com.manoj.fintech.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationPage {

    private WebDriver driver;

    public NavigationPage(WebDriver driver) {
        this.driver = driver;
    }

    private By openNewAccount = By.linkText("Open New Account");
    private By accountsOverview = By.linkText("Accounts Overview");
    private By transferFunds = By.linkText("Transfer Funds");
    private By billPay = By.linkText("Bill Pay");
    private By findTransactions = By.linkText("Find Transactions");
    private By updateContactInfo = By.linkText("Update Contact Info");
    private By requestLoan = By.linkText("Request Loan");
    private By logout = By.linkText("Log Out");

    private By pageHeader = By.cssSelector("#rightPanel > h1");

    public void goToOpenNewAccount() {
        driver.findElement(openNewAccount).click();
    }

    public void goToAccountsOverview() {
        driver.findElement(accountsOverview).click();
    }

    public void goToTransferFunds() {
        driver.findElement(transferFunds).click();
    }

    public void goToBillPay() {
        driver.findElement(billPay).click();
    }

    public void goToFindTransactions() {
        driver.findElement(findTransactions).click();
    }

    public void goToUpdateContactInfo() {
        driver.findElement(updateContactInfo).click();
    }

    public void goToRequestLoan() {
        driver.findElement(requestLoan).click();
    }

    public void logout() {
        driver.findElement(logout).click();
    }

    public String getHeader() {
        return driver.findElement(pageHeader).getText();
    }
}
