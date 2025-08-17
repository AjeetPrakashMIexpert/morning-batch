package adactinhotellogin;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class MultiSelectDropDown {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement element = driver.findElement(By.xpath("(//div[@class=' css-1hwfws3'])[3]"));
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		//Thread.sleep(6000);
		//js.executeScript("arguments[0].click();", element);
		element.click();
		//Thread.sleep(5000);
		List<WebElement> elements = driver.findElements(By.xpath("(//div[@class=' css-1hwfws3'])[3]"));
		System.out.println(elements.size());
//		for(WebElement e : elements) {
//			String text = e.getText();
//			System.out.println(text);
//			e.click();
//			//Thread.sleep(3000);
//		}
		
		for(int i=0;i<elements.size();i++) {
			WebElement element2 = elements.get(i);
			System.out.println(element2.getText());
			element2.click();
			
		}
		
		

		

		
		
		
	}

}
