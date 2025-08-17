package fullspagecreenshot;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

public class FullPageScreenShot {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
	
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.patanjaliayurved.net/");
		driver.manage().window().maximize();
		Thread.sleep(4000);
		
		
		Screenshot s= new AShot().shootingStrategy(ShootingStrategies.viewportPasting(100)).takeScreenshot(driver);
		ImageIO.write(s.getImage(), "PNG", new File("C:\\Users\\noble\\Downloads\\FullPageScreenshot.png"));

		
	}
	


}
