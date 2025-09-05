package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptAlert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new  ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("name")).sendKeys("esh");
		driver.findElement(By.cssSelector("input[id='alertbtn']")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		
		//if  want the  confirmation message
		
		
		driver.findElement(By.id("confirmbtn")).click();
		driver.switchTo().alert().dismiss();
		
	}

}
