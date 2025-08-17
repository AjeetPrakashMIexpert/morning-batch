package adactinhotellogin;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	static WebDriver driver;//Avoid static unless you really want one browser shared across the entire test run.
	
	public static void LaunchUrl(String url) {
		driver=new ChromeDriver();
		driver.get(url);
	}
	
	public static void MaximizeBrowserWindow() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	public static String ExcelData(String sheetName,int rowNum,int cellNum) throws IOException {
	
	File f =new File("C:\\Users\\noble\\eclipse-workspace\\MorningBatch\\src\\test\\resources\\TestData.xlsx");
	
	//System.out.println("Exists: " + f.exists());
	//System.out.println("Size: " + f.length() + " bytes");
	
	FileInputStream fis=new FileInputStream(f);
	Workbook wb=new XSSFWorkbook(fis);
	Sheet sh=wb.getSheet(sheetName);
	Row r=sh.getRow(rowNum);
	Cell c=r.getCell(cellNum);
	
	DataFormatter d=new DataFormatter();// Handles both int & string and thus even if in excel cell integer value is there 
	//it will convert it to string
	String value = d.formatCellValue(c);
	fis.close();//important if you don't give it then test data sheet may get corrupt and code won't work after one time run
	
	
	return value;
	}
	
	public static void sendKeys(String xpath,String val) {
		driver.findElement(By.xpath(xpath)).sendKeys(val);
	}
	
	public static void click(String xpath) throws InterruptedException {
		driver.findElement(By.xpath(xpath)).click();
		Thread.sleep(3000);
	}
	
	public static void SelectFromDropdown(String xpath,String val) {
		WebElement element = driver.findElement(By.xpath(xpath));
		Select s=new Select(element);
		s.selectByVisibleText(val);
	}
	
	public static void takeScreenshot(String xpath,String systemPathToSaveScreenshot) throws IOException, InterruptedException {
		
		
		
		WebElement element = driver.findElement(By.xpath(xpath));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		Thread.sleep(3000);
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(systemPathToSaveScreenshot);
		FileUtils.copyFile(src, dest);
		
	}


}
