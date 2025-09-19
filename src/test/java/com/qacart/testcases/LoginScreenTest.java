package com.qacart.testcases;

import com.qacart.base.Base;
import com.qacart.screens.LoginScreen;
import io.appium.java_client.AppiumBy;
import org.testng.annotations.Test;

public class LoginScreenTest extends Base {

    LoginScreen loginScreen;
    @Test
    public void testCase1(){

        loginScreen = new LoginScreen(driver);
        loginScreen.fillEmailAndPassword("test@gmail.com", "Test123");


    }
}
