package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		
		driver.manage().window().maximize();
		
//		//.isDisplayed()
//		WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
//		boolean visible = logo.isDisplayed();
//		System.out.println("Display Status is: "+visible);
		
		//.isEnabled()
		boolean enable_stat = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println("Enable Status: "+enable_stat);
	}
}
