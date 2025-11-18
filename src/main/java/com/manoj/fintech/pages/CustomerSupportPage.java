package com.manoj.fintech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CustomerSupportPage {

    WebDriver driver;

    @FindBy(id = "category")
    private WebElement categoryDropdown;

    @FindBy(id = "subject")
    private WebElement subjectInput;

    @FindBy(id = "message")
    private WebElement messageInput;

    @FindBy(css = "input[value='Submit']")
    private WebElement submitButton;

    @FindBy(id = "responseMessage")
    private WebElement responseMessage;

    public CustomerSupportPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void submitSupportTicket(String category, String subject, String message) {

        categoryDropdown.sendKeys(category);
        subjectInput.clear();
        subjectInput.sendKeys(subject);

        messageInput.clear();
        messageInput.sendKeys(message);

        submitButton.click();
    }

    public String getResponseMessage() {
        return responseMessage.getText().trim();
    }
}
