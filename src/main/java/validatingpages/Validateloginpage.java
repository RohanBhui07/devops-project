package validatingpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Validateloginpage {
	
	
	@Test
	public void validateLoginpages() throws InterruptedException {
		WebDriver driver = new ChromeDriver ();
	    driver.manage().window().maximize();
	    driver.get("https://www.puneripattern.com/");
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("(//button[@Type='button'])[7]")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.linkTest("About Us")).click();
	    Thread.sleep(3000);
	    
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		 Assert.assertEquals(actualTitle,"About Us | puneripattern");
		 System.out.println("Title matched");
		 
		
		 driver.close();
		
		
	}


	}

		


