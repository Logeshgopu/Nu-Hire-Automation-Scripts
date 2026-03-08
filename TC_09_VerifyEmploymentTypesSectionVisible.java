package MyProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_09_VerifyEmploymentTypesSectionVisible {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://dev-nuaura.nulogic.io:4004/login");
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("logesh.gopu@nulogic.io");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Test@123");
		driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[contains(text(),'Organization')]")).click();
		Thread.sleep(3000);

		WebElement emp = driver.findElement(By.xpath("//div[contains(text(),'Employment Types')]"));

		if(emp.isDisplayed()) {
			System.out.println("TC_09 Passed - Employment Types visible");
		}

		driver.quit();
	}
}