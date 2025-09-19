package com.qacart.screens;

import com.qacart.base.Base;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginScreen extends Base {
    public LoginScreen(AndroidDriver driver){
        this.driver= driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy (xpath = "//android.widget.EditText[@index='1']")
    private WebElement emailField;

    @AndroidFindBy (xpath = "//android.widget.EditText[@index='2']")
    private WebElement passwordField;

    @AndroidFindBy (xpath = "//*[@text='Login']")
    private WebElement loginButton;

    public void fillEmailAndPassword(String email, String password){
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        loginButton.click();
    }
}
