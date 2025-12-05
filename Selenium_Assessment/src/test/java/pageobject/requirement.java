package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class requirement {
	public static WebDriver driver;
	
	public static void clickRequirement() {
		driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active toggle']")).click();
	}
	public static void selectJobTitle() {
		driver.findElement(By.className("oxd-select-text-input")).isSelected();
	}
	public static void selectVacancy() {
		driver.findElement(By.className("class=\"oxd-select-text oxd-select-text--active\"")).isSelected();
	}
	public static void hiringManager() {
		driver.findElement(By.name("oxd-select-text-input")).isSelected();
	}
	public static void status() {
		driver.findElement(By.className("class=\"oxd-select-text oxd-select-text--active\"")).isSelected();
	}
	public static void entercandidateName(String Name) {
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(Name);
	}
	public static void enterKeyword(String keyword) {
		driver.findElement(By.xpath("//input[@placeholder='Enter comma seperated words...']")).sendKeys(keyword);
	}
	public static void selectmethod() {
		driver.findElement(By.xpath("//div[@class='oxd-select-text oxd-select-text--focus']")).isSelected();
	}
	public static void search() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
}
