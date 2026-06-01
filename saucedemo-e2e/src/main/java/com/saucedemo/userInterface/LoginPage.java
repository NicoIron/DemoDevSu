package com.saucedemo.userInterface;


import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target USERNAME = Target.the("username").locatedBy("//input[@id='user-name']");
    public static final Target PASSWORD = Target.the("password").locatedBy("//input[@id='password']");
    public static final Target LOGIN_BUTTON = Target.the("login button").locatedBy("//input[@id='login-button']");
    public static final Target ERROR_MESSAGE = Target.the("error message").locatedBy("//div[@class='error-message-container error']");

}
