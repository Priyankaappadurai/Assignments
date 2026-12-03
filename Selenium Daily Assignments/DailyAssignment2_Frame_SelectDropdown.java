package Selenium_DailyAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/* Launch the HTML page in Chrome. https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html
Locate the iframe using its ID.
Switch to the iframe.
Locate the dropdown using its ID.
Select Green using Selenium's Select class. */

public class DailyAssignment2_Frame_SelectDropdown {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html");
		Thread.sleep(2000);
		
		WebElement frame =  driver.findElement(By.id("colorFrame"));
		driver.switchTo().frame(frame);
		WebElement colour = driver.findElement(By.id("colorDropdown"));
		Select colourdropdown = new Select(colour);
		colourdropdown.selectByValue("green");
		//colourdropdown.selectByIndex(3);
		//colourdropdown.selectByVisibleText("Green");
		Thread.sleep(2000);
		driver.quit();
		
		

	}

}
