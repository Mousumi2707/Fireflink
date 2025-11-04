/*package com.ninja.crm.campaigns;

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
import com.ninja.crm.generic.objectrepository.CreateProductPage;
import com.ninja.crm.generic.objectrepository.HomePage;
import com.ninja.crm.generic.objectrepository.LoginPage;
import com.ninja.crm.generic.objectrepository.ProductsPage;
import com.ninja.crm.generic.webdriverutility.WebdriverUtility;

public class AddProductTest {

	@Test
	public void addProductWithMandatoryFieldsTest() throws Throwable {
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
		hp.getProducts().click();

		ProductsPage pp = new ProductsPage(driver);
		pp.getCreateProduct().click();

		ExcelUtility eUtil = new ExcelUtility();
		JavaUtility jUtil = new JavaUtility();
		String prodName = eUtil.getDataFromExcel("product", 1, 0) + "_" + jUtil.randomNumber(2000);
		String Qty = eUtil.getDataFromExcel("product", 1, 1);
		String price = eUtil.getDataFromExcel("product", 1, 2);

		CreateProductPage cpp = new CreateProductPage(driver);
		cpp.getProductName().sendKeys(prodName);
		cpp.getQuantity().clear();
		cpp.getQuantity().sendKeys(Qty);

		cpp.getPrice().clear();
		cpp.getPrice().sendKeys(price);

		wu.selectOptionByVisibleText(cpp.getProductCategoryDropdown(), "Electricals");
		wu.selectOptionByVisibleText(cpp.getVendorDropdown(), "Vendor_54513 - (Electronics)");

		cpp.getAddProductBtn().click();
		driver.quit();
	}

}*/
