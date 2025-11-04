/*package com.ninja.crm.campaigns;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.Test;

import com.ninja.crm.generic.fileutility.ExcelUtility;
import com.ninja.crm.generic.fileutility.PropertiesUtility;
import com.ninja.crm.generic.javautility.JavaUtility;
import com.ninja.crm.generic.objectrepository.CampaignsPage;
import com.ninja.crm.generic.objectrepository.CreateCampaignPage;
import com.ninja.crm.generic.objectrepository.HomePage;
import com.ninja.crm.generic.objectrepository.LoginPage;

import com.ninja.crm.generic.webdriverutility.WebdriverUtility;

public class CreateCampaignsTest {
	@Test
	public void createCampaignsWithMandatoryFieldsTest() throws Throwable {

		PropertiesUtility pu = new PropertiesUtility();
		String URL = pu.getDataFromPropertiesFile("url");
		String UN = pu.getDataFromPropertiesFile("username");
		String PWD = pu.getDataFromPropertiesFile("password");

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);

		WebdriverUtility wu = new WebdriverUtility();
		wu.setImplicitlyWait(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToCRM(URL, UN, PWD);

		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();
		
		JavaUtility ju = new JavaUtility();
		ExcelUtility eu = new ExcelUtility();
		String campaignName = eu.getDataFromExcel("campaigns", 1, 0) + "_" + ju.randomNumber(2000);
		String targetSize = eu.getDataFromExcel("campaigns", 1, 1);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campaignName);
		ccp.getTargetSize().sendKeys(targetSize);
		ccp.getCreateCampaignBtn().click();

		wu.waitForElementToBeVisible(driver, hp.getToastMessage());
		String notif = hp.getToastMessage().getText();

		if (notif.contains("Successfully")) {
			System.out.println("Campaign created successfully: " + campaignName);
		} else {
			System.out.println("Campaign creation failed "+notif);
		}

		hp.getToastCross().click();
		wu.moveToElement(driver, hp.getProfile());
		hp.getLogout().click();
		driver.quit();
	}

	@Test
	public void createCampaignsWithStatusTest() throws Throwable {
		PropertiesUtility pu = new PropertiesUtility();
		String URL = pu.getDataFromPropertiesFile("url");
		String UN = pu.getDataFromPropertiesFile("username");
		String PWD = pu.getDataFromPropertiesFile("password");

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);

		WebdriverUtility wu = new WebdriverUtility();
		wu.setImplicitlyWait(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToCRM(URL, UN, PWD);

		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();

		JavaUtility ju = new JavaUtility();
		ExcelUtility eu = new ExcelUtility();
		String campaignName = eu.getDataFromExcel("campaigns", 1, 0) + "_" + ju.randomNumber(2000);
		String targetSize = eu.getDataFromExcel("campaigns", 1, 1);
		String status = eu.getDataFromExcel("campaigns", 1, 2);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campaignName);
		ccp.getTargetSize().sendKeys(targetSize);
		ccp.getCampaignStatus().sendKeys(status);

		Thread.sleep(5000);		
		ccp.getCreateCampaignBtn().click();

		wu.waitForElementToBeVisible(driver, hp.getToastMessage());
		String notif = hp.getToastMessage().getText();

		if (notif.contains("Successfully")) {
			System.out.println("Campaign created successfully: " + campaignName);
		} else {
			System.out.println("Campaign creation failed "+notif);
		}

		hp.getToastCross().click();
		wu.moveToElement(driver, hp.getProfile());
		hp.getLogout().click();
		driver.quit();

	}

	@Test
	public void createCampaignsWithExpectedDateTest() throws Throwable {
		PropertiesUtility pu = new PropertiesUtility();
		String URL = pu.getDataFromPropertiesFile("url");
		String UN = pu.getDataFromPropertiesFile("username");
		String PWD = pu.getDataFromPropertiesFile("password");

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);

		WebdriverUtility wu = new WebdriverUtility();
		wu.setImplicitlyWait(driver);

		LoginPage lp = new LoginPage(driver);
		lp.loginToCRM(URL, UN, PWD);

		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(driver);
		cp.getCreateCampaign().click();

		JavaUtility ju = new JavaUtility();
		ExcelUtility eu = new ExcelUtility();
		String campaignName = eu.getDataFromExcel("campaigns", 1, 0) + "_" + ju.randomNumber(2000);
		String targetSize = eu.getDataFromExcel("campaigns", 1, 1);
		String status = eu.getDataFromExcel("campaigns", 1, 2);

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(campaignName);
		ccp.getTargetSize().sendKeys(targetSize);
		ccp.getCampaignStatus().sendKeys(status);

		String expectedDate = ju.getFutureDate(10);
		ccp.getExpectedCloseDateCalendar().sendKeys(expectedDate);
		Thread.sleep(5000);
		ccp.getCreateCampaignBtn().click();
		wu.waitForElementToBeVisible(driver, hp.getToastMessage());
		String notif = hp.getToastMessage().getText();

		if (notif.contains("Successfully")) {
			System.out.println("Campaign created successfully: " + campaignName);
		} else {
			System.out.println("Campaign creation failed: " + notif);
		}

		hp.getToastCross().click();
		wu.moveToElement(driver, hp.getProfile());
		hp.getLogout().click();
		driver.quit();

	}

}*/
