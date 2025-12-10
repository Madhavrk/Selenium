package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame1
		WebElement fr1 =driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(fr1);
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
		
		//Switch back to the main Page
		driver.switchTo().defaultContent();
		
		//frame2
		WebElement fr2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(fr2);
		
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Vipin");
		driver.switchTo().defaultContent();
		
//		frame3
		WebElement fr3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(fr3);
		
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Hello");
		
		driver.switchTo().frame(0);		
		driver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1']")).click();
		
		driver.switchTo().defaultContent();
	}
}
