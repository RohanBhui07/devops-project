package validatingpages;


import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidateHomePage {

// Class - Collection of data member and member function
	
// data members	 - Variables
// member function - Methods
	
	int i=10;
	
	public void test() {
		
	System.out.println("hello");	
		
	}
	@Test
	public void validatehomepages() throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.puneripattern.com/");
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("(//button[@Type='button'])[7]")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.linkText("About Us")).click();
	    Thread.sleep(3000);
	    
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		 Assert.assertEquals(actualTitle,"About Us | puneripattern");
		 System.out.println("Title matched");
		 
		
		 driver.close();
		
	
	
	}	
 }

	    
	 

