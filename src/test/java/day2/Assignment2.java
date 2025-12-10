package day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args) {
		 
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoblaze.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("The total number of links are: "+links.size());
		
		List<WebElement> image = driver.findElements(By.tagName("img"));
		System.out.println("The total number of links are: "+image.size());
		
		driver.findElement(By.linkText("Iphone 6 32gb")).click();
		
		
		
	}
}
