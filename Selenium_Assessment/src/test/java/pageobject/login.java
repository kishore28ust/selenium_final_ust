package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import utility.Screenshot;

public class login {
	public static WebDriver driver;
	
	public static void launch() {
		driver = new EdgeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	public static void username(String Username) {
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys(Username);
	}
	public static void password(String Password) {
		driver.findElement(By.xpath("//*[@name='password']"));
	}
	public static void loginClick() {
		driver.findElement(By.name("//button[@type='submit']")).click();
		Screenshot img = new Screenshot();
		img.takeScreenshot(driver);
		driver.quit();
	}
}
