package xpathaxes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.myntra.com/men-casual-shirts");
		driver.manage().window().maximize();
		System.out.println("myntra "+driver.getTitle());
		String windowHandleMyntra = driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.TAB).get("https://www.amazon.in/Armani-Exchange-Analog-Watch-AX1951-Stainless/dp/B0CCHC7PN7/ref=sr_1_1_sspa?dib=eyJ2IjoiMSJ9.6iIr9u8jZvx5NJOyqChRJLsZkgakV5D9bJbyI7PE1j__Um9jHJb94sVWtMk0U2JVCx_GhcgvFIQ_5Uapyi5k4pLbUph95zht9lHPsKDXqwnPrBZO4aAvp7KC_hxB6TS9DKG0AOaq5JrlbTbbtVC9t8L52Kx77FUMWSxsjhb0z4lhwR5dQ4qArlnnBzmq77U6fiFAeN815UCBqP-WKixFrCGjNdac3gqR-pIXsVKHoqGyIQw6cEEfkMgUaw1JDz_5qs9nF15tNr1rMd4EhmUaZUazDwhQUwtlOqUprAT1GbQ.JsZDTnuZ3r0gOZf_bYktdE-e1nd-vkgjiSTerJgTqrU&dib_tag=se&keywords=rolex&nsdOptOutParam=true&qid=1755249867&s=watches&sr=1-1-spons&sp_csd=d2lkZ2V0TmFtZT1zcF9hdGY&th=1");
		System.out.println("amz "+driver.getTitle());
		String windowHandleAamazon = driver.getWindowHandle();
		driver.switchTo().window(windowHandleMyntra);
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.close();
		driver.switchTo().window(windowHandleAamazon);
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.close();
		
	}

}
