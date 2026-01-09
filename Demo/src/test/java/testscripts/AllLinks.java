package testscripts;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinks {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.flipkart.com");
	List<WebElement> alllink = driver.findElements(By.tagName("a"));
//	for(WebElement link:alllink)
//	{
//		String l = link.getAttribute("href");
//		System.out.println(l);
//		
//	}
	
	for(int i=0;i<alllink.size();i++)
	{
		String t = alllink.get(i).getAttribute("href");
		System.out.println(t);
	}
	driver.quit();
}
}
