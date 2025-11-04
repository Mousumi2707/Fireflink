package testpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.mousumi.practice.LoginPageFbPOM;

public class LoginTestFb {
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 LoginPageFbPOM lp =new LoginPageFbPOM(driver);
		 lp.loginFb("mou1999thewind@gmail.com", "mmmm");
	}

}
