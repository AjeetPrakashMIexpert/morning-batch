package timeelapsed;

import myntra.*;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TimeElapsed {

	public static void main(String[] args) throws InterruptedException, AWTException, IOException {
		long startTime = System.nanoTime();
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.myntra.com/men-casual-shirts");
//		driver.quit();
		
		MyntraOrderE2E.main(new String[]{});
		//here we are calling main method of class MyntraOrderE2E from package-myntra to this class TimeElapsed in package-timeelapsed
		//so import myntra.*
		//why {} in new String[]{}?
		//since every main method has the signature: public static void main(String[] args)
		//{} is just creating an empty array, making sure the signature main(String[] args) is satisfied safely.
		//When you normally run a program from command line like:
        //java MyntraOrderE2E hello world
        //The JVM automatically fills args with ["hello", "world"].
		//If you want to call it from another class, you must provide that array manually, since JVM won’t do it for you.
		//why not MyntraOrderE2E.main(null);
		//because if the main method tries to access args.length or iterate over it, it will throw a NullPointerException.
		
		long endTime = System.nanoTime();

		double elapsedTimeInSeconds = (endTime - startTime) / 1_000_000_000.0;

		
		System.out.println("Time elapsed: "+elapsedTimeInSeconds+" seconds");
		

	}

}
