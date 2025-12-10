package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownSelectDD {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement ddCountryEle  = driver.findElement(By.xpath("//select[@id='country']"));
		Select ddcountry = new Select(ddCountryEle);
		
		ddcountry.selectByVisibleText("France");
				
	}
}
