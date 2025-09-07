package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicScript1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://admin-demo.nopcommerce.com/login");
		
		String Tittle = driver.getTitle();
		
		System.out.println("Title is:" + Tittle);
		
		WebElement Emailbox = driver.findElement(By.id("Email"));
		
		Emailbox.clear();
		
		Emailbox.sendKeys("admin@yourstore.com");
		
        WebElement Password = driver.findElement(By.id("Password"));
        
	    Password.clear();
			
        Password.sendKeys("admin");
       
		
		driver.findElement(By.xpath("//button[@class=\"button-1 login-button\"]")).click();
		
		driver.manage().window().maximize();
		
		String Title2 = driver.getTitle();
		
		System.out.println("Title is:" + Title2);
		
		
		
	
		

	}

}
