package expectedconditionvsexpectedconditions;

public class ExpectedConditionvsExpectedConditions {
	

//	ExpectedCondition<T> (interface)
//
//	What it is: A generic interface in org.openqa.selenium.support.ui
//
//	Purpose: Represents a condition that can be evaluated repeatedly until it returns a non-null value (usually used with WebDriverWait).
//
//	Generic type <T>: The type of value the condition returns if successful.
//
//	Example:
//
//	ExpectedCondition<WebElement> condition = 
//	    ExpectedConditions.visibilityOfElementLocated(By.id("submitBtn"));
//
//
//	Here, ExpectedCondition<WebElement> is an object that can be evaluated by WebDriverWait.
//
//	2️⃣ ExpectedConditions (class)
//
//	What it is: A utility class in org.openqa.selenium.support.ui
//
//	Purpose: Provides static methods that return various ExpectedCondition objects.
//
//	Example methods:
//
//	ExpectedConditions.visibilityOf(element)
//	ExpectedConditions.elementToBeClickable(locator)
//	ExpectedConditions.titleContains("Home")
//
//
//	These methods return an instance of ExpectedCondition<T>, which you then pass to WebDriverWait.
	
	
	
	
//	What is :nth-of-type(1) in CSS?
//			✅ It’s called a:
//
//			Pseudo-class selector
//			Specifically, it's one of the structural pseudo-classes in CSS.
//
//			📘 Full Name:
//
//			:nth-of-type() — a structural pseudo-class that matches elements based on their position among siblings of the same type.
//
//			🔍 Syntax:
//			element:nth-of-type(n)
//
//
//			element = any HTML tag (e.g. div, p, li)
//
//			n = a number or formula (1, 2, 2n, 3n+1, etc.)
//
//			So:
//
//			p:nth-of-type(1)
//
//
//			...means:
//
//			"Select the first <p> among its siblings (same parent)."
//
}
