package adactinhotellogin;



import java.io.IOException;



public class BookingConfirmation extends BaseClass{
	
	public static void main(String[] args) throws InterruptedException, IOException {
						
		String url = ExcelData("Sheet1", 0, 0);
		String userId = ExcelData("Sheet1", 0, 1);
		String password = ExcelData("Sheet1", 0, 2);
		String firstName = ExcelData("Sheet1",0,3);
		String lastName = ExcelData("Sheet1",0,4);
		String address = ExcelData("Sheet1",0,5);
		String creditCardNumber = ExcelData("Sheet1",0,6);
		String cvv = ExcelData("Sheet1",0,7);
		
		LaunchUrl(url);
		MaximizeBrowserWindow();
		sendKeys("//input[@id='username']", userId);
		sendKeys("//input[@id='password']", password);
		click("//input[@id='login']");
		SelectFromDropdown("//select[@id='location']", "London");
		SelectFromDropdown("//select[@id='hotels']", "Hotel Sunshine");
		SelectFromDropdown("//select[@id='room_type']", "Super Deluxe");
		SelectFromDropdown("//select[@id='room_nos']", "10 - Ten");
		sendKeys("//input[@id='datepick_in']", "12/08/2025");
		sendKeys("//input[@id='datepick_out']", "12/08/2025");
		SelectFromDropdown("//select[@id='adult_room']", "2 - Two");
		SelectFromDropdown("//select[@id='child_room']", "1 - One");
		click("//input[@id='Submit']");
		click("//input[@id='radiobutton_0']");
		click("//input[@id='continue']");
		sendKeys("//input[@id='first_name']", firstName);
		sendKeys("//input[@id='last_name']", lastName);
		sendKeys("//textarea[@id='address']", address);
		sendKeys("//input[@id='cc_num']", creditCardNumber);
		SelectFromDropdown("//select[@id='cc_type']", "American Express");
		SelectFromDropdown("//select[@id='cc_exp_month']", "April");
		SelectFromDropdown("//select[@id='cc_exp_year']", "2029");
		sendKeys("//input[@id='cc_cvv']", cvv);
		click("//input[@id='book_now']");
		Thread.sleep(5000);
		takeScreenshot("//input[@id='order_no']","C:\\Users\\noble\\Downloads\\BookingConfirmation.png");

		
		
		
		
		
		
		
		

		

		
		
		
	}

}
