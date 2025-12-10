package day3;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classSelectorIntro {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("input[placeholder='Search for Products, Brands and More']")).sendKeys("shoes");
		List<WebElement> al =driver.findElements(By.tagName("img"));
		
		System.out.println(al.size());
	}
}
