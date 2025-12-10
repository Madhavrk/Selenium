package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

/*
 *1) Launch browser (Chrome)
 *2) Open URL https://demo.opencart.com
 *3) Validate title should be "Your Store"
 *4) close browser
 **/
public class FirstTestCase {

	public static void main(String[] args) {
		//1) Launch browser (Chrome)
		
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		//Edge Driver 
		WebDriver drive = new EdgeDriver();
		
		//2) Open URL https://demo.opencart.com
		driver.get("https://www.flipkart.com/");
		drive.get("https://demo.nopcommerce.com/");
		
		
		//3) Validate title should be "Your Store"
		String act_title = driver.getTitle();
		if(act_title.equals("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!")) {
			System.out.println("Test Passed");
		}else {
			System.out.println("Test Failed");
		}
		
		String name = drive.getTitle();
		if(name.equals("nopCommerce demo store")) {
			System.out.println("2nd Test case Passed");
		} else {
			System.out.println("2nd Test Case Failed.");
		}
		
		//*4) close browser
		//driver.close(); or
		driver.quit();
		drive.quit();
	}
}
