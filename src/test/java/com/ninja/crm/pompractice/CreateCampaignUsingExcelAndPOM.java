package com.ninja.crm.pompractice;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ninja.crm.generic.fileutility.ExcelUtility;
import com.ninja.crm.generic.fileutility.PropertiesUtility;
import com.ninja.crm.generic.objectrepository.CreateCampaignPage;
import com.ninja.crm.generic.objectrepository.HomePage;
import com.ninja.crm.generic.objectrepository.LoginPage;
import com.ninja.crm.generic.webdriverutility.JavaUtility;
import com.ninja.crm.generic.webdriverutility.WebdriverUtility;

public class CreateCampaignUsingExcelAndPOM {

	public static void main(String[] args) throws Throwable {

		ExcelUtility eLib = new ExcelUtility();
		PropertiesUtility pLib = new PropertiesUtility();
		WebdriverUtility wLib = new WebdriverUtility();
		JavaUtility jLib = new JavaUtility();

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);
		wLib.maximizeWindow(driver);
		wLib.waitForPageLoad(driver);

		String url = pLib.getDataFromPropertiesFile("url");
		String username = pLib.getDataFromPropertiesFile("username");
		String password = pLib.getDataFromPropertiesFile("password");

		driver.get(url);
		LoginPage login = new LoginPage(driver);
		login.loginToCRM(username, password);

		HomePage home = new HomePage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(home.getCampaigns())).click();

		driver.findElement(org.openqa.selenium.By.xpath("//span[text()='Create Campaign']")).click();

		String campaignName = eLib.getDataFromExcel("campaigns", 1, 0) + "_" + jLib.getRandomNumber();
		String targetSize = eLib.getDataFromExcel("campaigns", 1, 1);
		String status = eLib.getDataFromExcel("campaigns", 1, 2);
		String expDate = eLib.getDataFromExcel("campaigns", 1, 3);

		CreateCampaignPage createCampaign = new CreateCampaignPage(driver);
		createCampaign.createCampaign(campaignName, targetSize, status, expDate);

		createCampaign.getCreateCampaignBtn().click();

		String message = wait.until(ExpectedConditions.visibilityOf(home.getToastMessage())).getText();

		if (message.contains("Successfully Added")) {
			System.out.println("Campaign created successfully: " + campaignName);
		} else {
			System.out.println("Campaign creation failed");
		}

		driver.quit();
	}
}
