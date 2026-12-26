package redBeryTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Test {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.findElement(By.id("Title"));
		
		d.findElement(By.id("email")).sendKeys("abc@gmail.com");
		
		WebElement sle = d.findElement(By.id("select"));
		
		Select a = new Select(sle);
		
		a.selectByVisibleText("low");
		a.selectByVisibleText("medium");
		a.selectByVisibleText("high");
		
		d.findElement(By.id("sumbit-ticket")).click();
		
	   d.findElement(By.id("Sucess-Message")).isDisplayed();
		
		d.quit();
	}
}
