package day8;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Java");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		List<WebElement> list = driver.findElements(By.id("wikipedia-search-result-link"));
		System.out.println("The Number of links are: "+list.size());
		
		for(int i=0;i<list.size();i++) {
			list.get(i).click();
		}
		
	}	 
}
