package com.manoj.fintech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoanRequestPage {

    private WebDriver driver;

    @FindBy(id = "amount")
    private WebElement loanAmount;

    @FindBy(id = "downPayment")
    private WebElement downPayment;

    @FindBy(css = "input[value='Apply Now']")
    private WebElement applyBtn;

    @FindBy(id = "loanRequestResult")
    private WebElement resultMessage;

    public LoanRequestPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void applyLoan(String amount, String down) {
        loanAmount.clear();
        loanAmount.sendKeys(amount);

        downPayment.clear();
        downPayment.sendKeys(down);

        applyBtn.click();
    }

    public String getResultMessage() {
        try {
            return resultMessage.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
}
