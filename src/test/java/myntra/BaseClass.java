package myntra;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class BaseClass {

	//function returning webelement after finding it by xpath
	public static WebElement findElementUsingXpath(WebDriver driver,String xpath) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		return element;
	}	


	//function returning webelement after finding it by id
	public static WebElement findElementUsingId(WebDriver driver,String id) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
		return element;
	}	

	//function to wait till the page loads completely
	public static void waitForPageLoad(WebDriver driver) {
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(30));
		w.until((ExpectedCondition<Boolean>) wd -> {
			JavascriptExecutor js1= (JavascriptExecutor) wd;
			String readyState=(String) js1.executeScript("return document.readyState");
			return readyState.equals("complete");
		});

	}


	//function to switch driver to the latest opened browser window tab
	public static void switchDriverToLatestBrowserWindow(WebDriver driver) {
		ArrayList<String> tabs= new ArrayList<>(driver.getWindowHandles());//to get all the window handles
		driver.switchTo().window(tabs.get(tabs.size()-1));		
	}



	//function to alter ChromeOptions object to block notifications from Myntra Application when shirt image was clicked and I needed to select shirt size
	public static ChromeOptions suppressWebApplicationNotification(ChromeOptions options) {
		Map<String,Object> prefs=new HashMap<>();
		prefs.put("profile.default_content_setting_values.notifications", 2);
		options.setExperimentalOption("prefs", prefs);
		return options;
	}

	//function to alter ChromeOptions object to open url in incognito mode
	public static ChromeOptions incogintioMode(ChromeOptions options) {
		options.addArguments("--incognito");
		return options;
	}

	//function to delete all cookies
	public static WebDriver deleteAllTheCookies(WebDriver driver) {
		driver.manage().deleteAllCookies();
		return driver;		
	}


	//function to open url in maximized window
	public static void openURLinMaximizedWindow(WebDriver driver,String URL) {
		driver.get(URL);
		driver.manage().window().maximize();		
	}


	//function to scroll into view to product,click the product image and wait till new page loads
	public static void clickProduct(WebDriver driver,String productXpath) throws InterruptedException {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		boolean found=false;
		for(int i=0;i<10;i++) {
			try {			
				WebElement element = driver.findElement(By.xpath(productXpath));				
				js.executeScript("arguments[0].scrollIntoView(true)", element);				
				js.executeScript("arguments[0].click()",element);
				found=true;
				break;

			} catch (NoSuchElementException ex) {
				System.out.println("Product not found in current view, scrolling...");
				js.executeScript("window.scrollBy(0,1000);");
				Thread.sleep(3000);
			}
		}
		if(!found) {
			System.out.println("Product not found after scrolling!");
		}
		else {
			waitForPageLoad(driver);
		}}


	//function to extract latest myntra OTP from gmail
	public static String OTP(WebDriver driver) throws InterruptedException, AWTException {


		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {
			// 1. Open Gmail login page
			//driver.switchTo().newWindow(WindowType.TAB).get("https://mail.google.com/");---when i tried it this was not opening
			//a new tab in browser in the same incognito session where myntra site is open rather it opnes a 
			//new window in normal mode different from existing incognito windows
			String windowHandleGmail1 = driver.getWindowHandle();
			//System.out.println("before "+windowHandleGmail1);

			JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("window.open('https://mail.google.com/','-blank');");
			//"-blank" Opens in a new tab (or window depending on browser settings)

			//the gmail window tab is opened by java script not by driver so driver is still on the same myntra window handle 
			//and not on the gmail window handle 

			//switching to new window handle i.e gmail ;opened by java script
			switchDriverToLatestBrowserWindow(driver);


			String windowHandleGmail2 = driver.getWindowHandle();
			//System.out.println(windowHandleGmail2);


			// 2. Enter email    		
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId"))).sendKeys("seleniumjavaautomation2025@gmail.com");
			driver.findElement(By.id("identifierNext")).click();


			// 3. Enter password
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd"))).sendKeys("Accept@1234");
			//System.out.println(driver.getTitle());
			driver.findElement(By.id("passwordNext")).click();

			// 4. Wait for Gmail inbox to load
			wait.until(ExpectedConditions.titleContains("Inbox"));

			// 5. Search for Myntra emails
			WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
			searchBox.clear();
			//searchBox.sendKeys("subject:MYNTRA-S newer_than:1h");// Gmail search query for Myntra messages            
			//searchBox.submit();
			//not sure why above two lines don't filter the mail so tried other way as below:

			searchBox.sendKeys("subject:MYNTRA-S newer_than:1h" + Keys.ENTER);// Gmail search query for Myntra messages--
			//it will fetch with matching subject in last one hour


			waitForPageLoad(driver);

			//6.
			//WebElement firstEmail = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("table[role='grid'] tr.zA:nth-of-type(1)")));
			//firstEmail.click();




			//WebElement firstEmail =driver.findElement(By.xpath("(//table[@role='grid']//tr[contains(@class,'zA')])[1]"));
			WebElement firstEmail = findElementUsingXpath(driver,"(//table[@role='grid']//tr[contains(@class,'zA')])[1]");
			firstEmail.click();




			// 7. Wait for email body to load
			WebElement emailBody = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.a3s")));

			// 8. Extract OTP from email text
			String otp="";
			String emailText = emailBody.getText();
			if(!emailText.contains("is your OTP to login to Myntra")) {
				String str="Some error occured while getting OTP from gmail!!";
				System.out.println(str);
				otp=str;
				return otp;
			}
			otp = extractOTP(emailText);

			if (otp != null) {
				System.out.println("Latest Myntra OTP: " + otp);

			} else {
				System.out.println("No OTP found in latest Myntra email.");
			}
			return otp;
		} finally {

			//driver.close();
		}

	}

	// Helper method to extract a 4–6 digit OTP ,this method is called by OTP(WebDriver driver)
	public static String extractOTP(String text) {
		//Pattern pattern = Pattern.compile("\\b\\d{4,6}\\b");
		Pattern pattern = Pattern.compile("\\b\\d{4}\\b");
		Matcher matcher = pattern.matcher(text);
		if (matcher.find()) {
			return matcher.group();
		}
		return null;
	}

	//captures fill page screenshot and saves in destination path
	//To capture the entire screen (everything visible, including desktop, taskbar, popup windows, etc.), 
	//you need Java AWT Robot class, not Selenium.
	//Selenium’s TakesScreenshot only captures the browser viewport (not outside browser, not taskbar).
	public static void takeEntireScreenScreenShot(WebDriver driver,String dest) throws IOException {		
		try {
			
			Robot r=new Robot();
			Dimension scrrensize=Toolkit.getDefaultToolkit().getScreenSize();
			Rectangle screenRect=new Rectangle(scrrensize);
			BufferedImage screenFullImage=r.createScreenCapture(screenRect);
			ImageIO.write(screenFullImage,"png", new File(dest));
			
			
		} catch (AWTException | java.io.IOException ex) {
			System.out.println("Error while taking screenshot: " + ex.getMessage());
		}

	}

}

