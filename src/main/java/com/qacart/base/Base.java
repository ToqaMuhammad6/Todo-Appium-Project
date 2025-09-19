package com.qacart.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class Base {


    protected AndroidDriver driver;
    @Parameters({"deviceID", "deviceName", "platformName"})
    @BeforeClass
    public void beforeClass(String deviceID, String deviceName, String platformName) throws IOException {

        File propFile = new File("src/main/resources/config/config.properties");
        FileInputStream inputStream = new FileInputStream(propFile);

        Properties prop = new Properties();

        prop.load(inputStream);

        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(deviceID)
                .setPlatformName(platformName)
                .setDeviceName(deviceName)
                .setAutomationName(prop.getProperty("androidAutomationName"))
                .setAppPackage(prop.getProperty("androidPackage"))
                .setAppActivity(prop.getProperty("androidActivity"));

         driver = new AndroidDriver(new URL(prop.getProperty("appiumServerLink")), options);
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

    }



    @AfterClass
    public void afterClass(){
        driver.terminateApp("com.todoqacart");



    }
}
