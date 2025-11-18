package com.manoj.fintech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FundsTransferPage {

    private WebDriver driver;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(css = "input[value='Transfer']")
    private WebElement transferBtn;

    @FindBy(css = "#rightPanel .title")
    private WebElement confirmationMessage;

    public FundsTransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectFromAccount(String value) {
        fromAccountDropdown.sendKeys(value);
    }

    public void selectToAccount(String value) {
        toAccountDropdown.sendKeys(value);
    }

    public void enterAmount(String amount) {
        amountInput.clear();
        amountInput.sendKeys(amount);
    }

    public void clickTransfer() {
        transferBtn.click();
    }

    public String getMessage() {
        return confirmationMessage.getText().trim();
    }

    public void doTransfer(String fromAcc, String toAcc, String amount) {
        selectFromAccount(fromAcc);
        selectToAccount(toAcc);
        enterAmount(amount);
        clickTransfer();
    }
}
