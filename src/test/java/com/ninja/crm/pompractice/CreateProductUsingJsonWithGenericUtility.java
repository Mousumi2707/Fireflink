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
import com.ninja.crm.generic.fileutility.JsonUtility;
import com.ninja.crm.generic.objectrepository.CreateProductPage;
import com.ninja.crm.generic.objectrepository.HomePage;
import com.ninja.crm.generic.objectrepository.LoginPage;
import com.ninja.crm.generic.objectrepository.ProductsPage;
import com.ninja.crm.generic.webdriverutility.JavaUtility;
import com.ninja.crm.generic.webdriverutility.WebdriverUtility;

public class CreateProductUsingJsonWithGenericUtility {

	public static void main(String[] args) throws Throwable {

		ExcelUtility eLib = new ExcelUtility();
		JsonUtility jLib = new JsonUtility();
		JavaUtility jUtil = new JavaUtility();
		WebdriverUtility wLib = new WebdriverUtility();

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);
		wLib.maximizeWindow(driver);
		wLib.waitForPageLoad(driver);

		String url = jLib.getDataFromJsonFile("url");
		String username = jLib.getDataFromJsonFile("username");
		String password = jLib.getDataFromJsonFile("password");

		driver.get(url);
		LoginPage login = new LoginPage(driver);
		login.loginToCRM(username, password);

		HomePage home = new HomePage(driver);
		home.getProducts().click();

		ProductsPage productPage = new ProductsPage(driver);
		productPage.getCreateProduct().click();

		int rowCount = eLib.getRowCount("product");
		CreateProductPage createProduct = new CreateProductPage(driver);

		for (int i = 1; i <= rowCount; i++) {
			String baseProduct = eLib.getDataFromExcel("product", i, 0);
			String quantity = eLib.getDataFromExcel("product", i, 1);
			String price = eLib.getDataFromExcel("product", i, 2);
			String category = "Electronics";
			String vendor = "Vendor_96463 - (Electronics)";
			String productName = baseProduct + "_" + jUtil.getRandomNumber();

			createProduct.getProductName().clear();
			createProduct.getProductName().sendKeys(productName);
			createProduct.getQuantity().clear();
			createProduct.getQuantity().sendKeys(quantity);
			createProduct.getPrice().clear();
			createProduct.getPrice().sendKeys(price);

			wLib.selectOptionByText(createProduct.getProductCategoryDropdown(), category);
			wLib.selectOptionByText(createProduct.getVendorDropdown(), vendor);

			createProduct.getAddProductBtn().click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			String toastText = wait.until(ExpectedConditions.visibilityOf(home.getToastMessage())).getText();

			if (toastText.contains("Successfully Added")) {
				System.out.println("Product creation successful: " + toastText);
			} else {
				System.out.println("Product creation failed or already exists");
			}

		}

		driver.quit();
	}
}
