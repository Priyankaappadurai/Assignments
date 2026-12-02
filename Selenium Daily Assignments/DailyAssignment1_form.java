package Selenium_DailyAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/* Assignment-2nd dec 2026
Enter username using ID and enter gsit
Locate password using NAME and enter gsit@123
Use findElements() and select all colors using a loop  */


import org.openqa.selenium.chrome.ChromeDriver;

public class DailyAssignment1_form {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(2000);
		
		WebElement UserID = driver.findElement(By.id("username"));
		UserID.sendKeys("gsit");
		Thread.sleep(1000);
		WebElement UserName = driver.findElement(By.name("pass"));
		UserName.sendKeys("gsit@123");
		Thread.sleep(1000);
		
		List<WebElement> colours = driver.findElements(By.name("color"));
		colours.get(0).click();
		Thread.sleep(1000);
		colours.get(1).click();
		Thread.sleep(1000);
		colours.get(2).click();
		Thread.sleep(1000);
		
		WebElement login = driver.findElement(By.id("loginBtn"));
		login.click();
		
		
		
		
		
		

	}

}
