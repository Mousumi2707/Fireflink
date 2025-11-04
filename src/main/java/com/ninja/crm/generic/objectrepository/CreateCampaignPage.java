package com.ninja.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	private WebDriver driver;

	public CreateCampaignPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "campaignName")
	private WebElement campaignName;

	@FindBy(name = "targetSize")
	private WebElement targetSize;

	@FindBy(name = "campaignStatus")
	private WebElement campaignStatusDropdown;

	@FindBy(name = "expectedCloseDate")
	private WebElement expectedCloseDateCalendar;

	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createCampaignBtn;

	public WebElement getCampaignName() {
		return campaignName;
	}

	public WebElement getTargetSize() {
		return targetSize;
	}

	public WebElement getCampaignStatusDropdown() {
		return campaignStatusDropdown;
	}

	public WebElement getExpectedCloseDateCalendar() {
		return expectedCloseDateCalendar;
	}

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}

	// === Business Library ===
	public void createCampaign(String name, String target, String status, String expDate) {
		campaignName.clear();
		campaignName.sendKeys(name);
		targetSize.clear();
		targetSize.sendKeys(target);
		expectedCloseDateCalendar.sendKeys(expDate); // if it's a simple input-type=date field
	}
}
