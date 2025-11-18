package com.manoj.fintech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class TransactionHistoryPage {

    private WebDriver driver;

    // Table rows
    @FindBy(xpath = "//table[@id='transactionTable']/tbody/tr")
    private List<WebElement> transactions;

    // Column headers
    @FindBy(xpath = "//table[@id='transactionTable']/thead/tr/th")
    private List<WebElement> headers;

    public TransactionHistoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Count of transaction rows
    public int getTransactionCount() {
        return transactions.size();
    }

    // Validate required columns
    public boolean hasValidColumns() {
        if (headers.isEmpty()) {
            return false;
        }

        boolean hasDate = headers.stream().anyMatch(h -> h.getText().toLowerCase().contains("date"));
        boolean hasType = headers.stream().anyMatch(h -> h.getText().toLowerCase().contains("transaction"));
        boolean hasAmount = headers.stream().anyMatch(h -> h.getText().toLowerCase().contains("amount"));

        return hasDate && hasType && hasAmount;
    }
}
