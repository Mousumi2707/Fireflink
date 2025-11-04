package com.ninja.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	private WebElement usernameTextField;
	
	@FindBy(id = "inputPassword")
	private WebElement passwordTextField;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement signinBtn;

	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getSigninBtn() {
		return signinBtn;
	}
    public void loginToCRM(String username,String password) {
    	getUsernameTextField().sendKeys(username);
    	getPasswordTextField().sendKeys(password);
    	signinBtn.click();
    	
    }
}
