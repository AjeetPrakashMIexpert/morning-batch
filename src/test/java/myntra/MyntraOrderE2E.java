package myntra;

import java.awt.AWTException;
import java.io.IOException;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;





public class MyntraOrderE2E extends BaseClass {

	public static void main(String[] args) throws InterruptedException, AWTException, IOException {

		//to suppress notifications on myntra AJEET
		ChromeOptions options=new ChromeOptions();
		suppressWebApplicationNotification(options);


		//to open chrome in incognito mode
		incogintioMode(options);

		WebDriver driver=new ChromeDriver(options);

		//to delete all the cookies
		deleteAllTheCookies(driver);

		//to open URL
		String URL="https://www.myntra.com/men-casual-shirts";
		openURLinMaximizedWindow(driver,URL);
		Thread.sleep(3000);

		//to scroll into view the shirt to be ordered and click image and wait for page to load
		String productXpath= "//img[@title='Roadster Men Navy Blue  Magenta Pink Regular Fit Checked Casual Shirt']";
		clickProduct(driver,productXpath);


		//switching to newly opened browser window	
		switchDriverToLatestBrowserWindow(driver);

		//click the radio button for the size of your shirt
		String shirtSizeXpath="//p[contains(@class,'size-buttons-unified-size') and contains(text(),'40')]";
		findElementUsingXpath(driver,shirtSizeXpath).click();

		//click on Add to bag button
		String addToBagXpath="//div[contains(@class,'pdp-add-to-bag') and contains(text(),'ADD TO BAG')]";
		findElementUsingXpath(driver,addToBagXpath).click();


		//click on Go to bag button
		String goToBagXpath="//a[@href='/checkout/cart']/span[contains(text(),'GO TO BAG')]";
		findElementUsingXpath(driver,goToBagXpath).click();

		//wait for the shopping page to load
		waitForPageLoad(driver);


		//click on Enter Pin Code button
		String pinCodeXpath="//div[contains(@class,'addressStripV2-base-changeBtn') and contains(text(),'ENTER PIN CODE')]";
		findElementUsingXpath(driver,pinCodeXpath).click();

		//enter pincode
		String pinCodeVal="805110";
		String pinCodeTextXpath="//input[@id='pincode']";
		findElementUsingXpath(driver,pinCodeTextXpath).sendKeys(pinCodeVal);

		//click on Check
		String checkXpath="//div[contains(@class,'CheckDeliveryModalV2-base-checkBtn') and contains(text(),'CHECK')]";
		findElementUsingXpath(driver,checkXpath).click();
		Thread.sleep(7000);
		
		//print delivery date
		String deliveryDateXpath="//span[contains(@class,'itemComponents-base-highlightedMessage')]";
		System.out.println("Delivery date: "+findElementUsingXpath(driver,deliveryDateXpath).getText());
		
		
		//click place order button
		String placeOrderXpath="//div[@class='css-xjhrni' and contains(text(),'PLACE ORDER')]";
		findElementUsingXpath(driver,placeOrderXpath).click();
		waitForPageLoad(driver);
		
		
		//enter mobile number
		String mobNumber="9241015183";
		String mobNumberXpath="//input[@autocomplete='new-password']";
		findElementUsingXpath(driver,mobNumberXpath).sendKeys(mobNumber);
		
		
		//click consent checkbox
		String consentXpath="//input[@class='consentCheckbox']";
		findElementUsingXpath(driver,consentXpath).click();
		
		//click on continue button
		String continueXpath="//div[@class='submitBottomOption' and contains(text(),'CONTINUE')]";
		findElementUsingXpath(driver,continueXpath).click();

        Thread.sleep(4000);
        
        
		//fetching AKAMAI BOT time duration value and then will use the same to wait that much before entering otp
		WebElement element2 = driver.findElement(By.id("sec-cpt-if"));
		//String timeVal = element2.getAttribute("data-duration");//method deprecated
		int timeValInt = 0;
		@Nullable
		String timeVal = element2.getDomAttribute("data-duration");
		if(timeVal != null) {
			timeValInt = Integer.parseInt(timeVal);
		}

        //waiting for AKAMI DURATION plus 2 more seconds
		Thread.sleep((timeValInt+2)*1000);


		//click on continue post Akamai timer
		findElementUsingXpath(driver,continueXpath).click();
		waitForPageLoad(driver);

		//download SMS Forwarder app from google play store then go to Settings>Email Setting>Select Use Gmail radio button and 
		//enter the gmail address-seleniumjavaautomation2025@gmail.com(i created new gmail account just to send myntra otp from mobile no.
		//9241015183 to the gmail and then parse that to enter otp in real time...anyway in the same app go to Filters>Click on + to add new filter
		//enter the same email>click Next>"Forward Without Conditions" keep this toggle off else it will forward all mobile messages to gmail>check
		//Ignore case sensitive and Use wildcards(*) checkboxes and in From who field eneter ".*-MYNTRA-S" then click Next>Toggle 
		//ON "Allow messages containing the following words(OTP,Pin,Password,Bank)" and click on Next>Click Next for "Replace words">In Email Subject edit if any change needed>Save results and Show 
		//result notification and click on Next>finally on Summary click on Done and under "Results" tab in app you can see all incoming messages and 
		//message sent to gmail will initially have status "Sending" and then finally it will become "Success" in realtime and now in your
		//gmail account you can see the Myntra message containing OTP
		
		Thread.sleep(10000);

		String windowHandleMyntra = driver.getWindowHandle();
		String otp = OTP(driver);
		driver.switchTo().window(windowHandleMyntra);
		if(otp.contains("error")) {
			System.out.println("Some error occured while getting OTP from gmail!!\nAborting online shopping...");
			return;
		}
		else {
			String otpField1Xpath="//input[@data-val='0']";
			String otpField2Xpath="//input[@data-val='1']";
			String otpField3Xpath="//input[@data-val='2']";
			String otpField4Xpath="//input[@data-val='3']";
			findElementUsingXpath(driver,otpField1Xpath).sendKeys(otp.charAt(0)+"");
			findElementUsingXpath(driver,otpField2Xpath).sendKeys(otp.charAt(1)+"");
			findElementUsingXpath(driver,otpField3Xpath).sendKeys(otp.charAt(2)+"");
			findElementUsingXpath(driver,otpField4Xpath).sendKeys(otp.charAt(3)+"");			
		}


		waitForPageLoad(driver);




		//when the page title is shopping page then not sure why if first time checkbox for shirt is automatically selected then next time it is not selected by default 
		//if selected total mrp,discount on mrp,coupon discount,platform fee and total amount are displayed but if not selected then only total mrp=0 is displayed which causes failiure
		//so first we will check if this checkbox is selected we wont click else we will click

		//The tricky part here is that your “checkbox” is actually just an SVG rectangle —
		//there’s no <input type="checkbox"> to query with .isSelected().

		//That means Selenium can’t directly ask “is it checked?” — you need to detect it by the SVG’s class, style, or attribute changes that occur when it’s checked.
		//When unchecked, class is bulkActionStrip-inActiveIcon.
		//When checked, it probably changes to something like bulkActionStrip-activeIcon or changes fill color.



        //if the product to be ordered checkbox is not selected then selecting it
		//driver.findElement(By.xpath("//*[local-name()='svg' and contains(@class,'bulkActionStrip-activeIcon')]")).click();
		//SVG elements behave differently in XPath and Selenium, especially in Chrome.
		//In XPath, sometimes you need local-name() to match it reliably
		String itemSelectedXpath="//*[local-name()='svg' and contains(@class,'bulkActionStrip')]";
		WebElement e = findElementUsingXpath(driver,itemSelectedXpath);
		@Nullable
		String domAttribute = e.getDomAttribute("class");
		if(domAttribute.contains("inActiveIcon")) {
			e.click();
			Thread.sleep(3000);

		}
		else {
			System.out.println("Item is already checked on Shopping Bag page.");
		}
		
		String mrpXpath="//div[@class='priceDetail-base-row ']//span[@class='priceDetail-base-value ']";
		String discountMrpXpath="//span[@class='priceDetail-base-value priceDetail-base-discount']";
		String couponDiscountXpath="//div[contains(@class,'priceDetail-base-row')]//span[contains(@class,'priceDetail-base-action')]";
		String platformFeeXpath="//span[@class='priceDetail-base-value']";
		String totalAmountXpath="//div[contains(@class,'priceDetail-base-total')]/span[contains(@class,'priceDetail-base-value')]";
		System.out.println("Total MRP: "+findElementUsingXpath(driver,mrpXpath).getText());
		System.out.println("Discount on MRP: "+findElementUsingXpath(driver,discountMrpXpath).getText());			
		System.out.println("Coupon Discount: "+findElementUsingXpath(driver,couponDiscountXpath).getText());
		System.out.println("Platform Fee: "+findElementUsingXpath(driver,platformFeeXpath).getText());
		System.out.println("Total Amount: "+findElementUsingXpath(driver,totalAmountXpath).getText());
		
		//click place order button on shopping page
		String placeOrderShoppingXpath="//button[@class='css-ibwr57']";
		findElementUsingXpath(driver,placeOrderShoppingXpath).click();


		//to wait till the page loads completely
		//WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(15));
		//			w.until((ExpectedCondition<Boolean>) wd -> {
		//				System.out.println(driver.getTitle());
		//				JavascriptExecutor js1= (JavascriptExecutor) wd;
		//				String readyState=(String) js1.executeScript("return document.readyState");
		//				return readyState.equals("complete");
		//});//not sure why it does not work here

		Thread.sleep(7000);
		//waitForPageLoad(driver);

		//give-default address already exists in the system ;then select the default address radio button
		boolean case1 = driver.getTitle().equalsIgnoreCase("ADDRESS");
		String defaultAddressXpath="//*[local-name()='svg' and contains(@class,'addressBlocks-base-radioIcon')]";
		findElementUsingXpath(driver,defaultAddressXpath).click();;



		if(!case1) {
			System.out.println("Some issue on Select Delivery Address page.");
		}
		else {
			waitForPageLoad(driver);
			String placeOrderButtonId="placeOrderButton";			
			findElementUsingId(driver,placeOrderButtonId).click();

			//to wait till the page loads completely
			//WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(15));
			//				w.until((ExpectedCondition<Boolean>) wd -> {
			//					JavascriptExecutor js1= (JavascriptExecutor) wd;
			//					String readyState=(String) js1.executeScript("return document.readyState");
			//					return readyState.equals("complete");
			//				});//

			//Thread.sleep(10000);
			waitForPageLoad(driver);
			//payment by cod..works fine accept issue from myntra side they are not allowing cod it seems.
			findElementUsingId(driver,"cod").click();
			findElementUsingId(driver,"cod-cod").click();
			findElementUsingId(driver,"action-cod").click();
			

			//payment by card
			//				driver.findElement(By.xpath("//div[@id='card']//span[contains(text(),'Credit/Debit Card')]")).click();
			//				driver.findElement(By.xpath("//input[@id='cardNumber']")).sendKeys("4514561802389447");
			//				driver.findElement(By.xpath("//input[@id='cardName']")).sendKeys("AJEET PRAKASH");
			//driver.findElement(By.xpath("//input[@id='expiry']")).sendKeys("05/29");

			//				And from the label "Valid Thru (MM/YY)", this is clearly a credit/debit card expiry date field.
			//				Here’s why Selenium enters it wrong:
			//				The site’s JavaScript adds the / automatically
			//				Many payment forms auto-insert the slash after typing the month.
			//				You send "05/29"
			//				The site’s JS adds / after 05 → becomes 05/
			//				Then Selenium continues typing /29 → the extra / gives 05//2.
			//				Maxlength is 5
			//				Since "05//2" already has 5 characters, the last digit (9) gets cut off.

			//				driver.findElement(By.xpath("//input[@id='expiry']")).sendKeys("0529");
			//				driver.findElement(By.xpath("//input[@id='cvv']")).sendKeys("328");
			//				driver.findElement(By.xpath("//button[@id='action-card']")).click();
			
			
			//to fetch the error on payments page
			String paymentErrId="PAYMENT_ERROR_OPTIONS_ID";
			WebElement errStr=findElementUsingId(driver,paymentErrId);
			System.out.println(errStr.getText());
			
			//take screenshot of the payment page
			String dest="C:\\Users\\noble\\OneDrive\\Desktop\\MyntraOrder.png";
			takeEntireScreenScreenShot(driver,dest);

			driver.quit();

		}
	}

}



