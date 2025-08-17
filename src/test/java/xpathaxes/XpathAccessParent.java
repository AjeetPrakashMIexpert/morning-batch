package xpathaxes;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAccessParent {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.nutrelanutrition.com/collections/best-seller");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		//String val="//div/a[contains(text(),'Patanjali Nutrela Vitamin B12 - 30 Veg Capsules (Pack of 1)')]//parent::div//following-sibling::form";
		String val="//div/a[contains(text(),'Patanjali Nutrela Vitamin B12 - 30 Veg Capsules (Pack of 1)')]/parent::div//following-sibling::form";	
		WebElement element = driver.findElement(By.xpath(val));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		element.click();

		
		
	}

}
