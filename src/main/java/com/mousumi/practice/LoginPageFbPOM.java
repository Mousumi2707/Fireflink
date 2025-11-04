package com.mousumi.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFbPOM {
	//declare
@FindBy(id="email")
private WebElement unTF;
@FindBy(id="pass")
private WebElement passTF;
public WebElement getUnTF() {
	return unTF;
}
public WebElement getPassTF() {
	return passTF;
}
//intialize
public LoginPageFbPOM(WebDriver driver){
	PageFactory.initElements(driver,this);
}
public void loginFb(String un, String pwd) {
	getUnTF().sendKeys(un);
	getPassTF().sendKeys(pwd);
}
}
