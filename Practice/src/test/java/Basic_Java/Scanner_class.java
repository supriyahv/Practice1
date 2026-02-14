package Basic_Java;

import java.util.Random;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Scanner_class {
	
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);//get data from user 
		System.out.println("Enter the browser");
		String BROWSER = s.next();//capture the data given by user at run time 
		System.out.println(BROWSER);
		
		Random ran = new Random();
		System.out.println(ran.nextInt(100));
		
		WebDriver driver = null;
		
		if(BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}else {
			driver = new EdgeDriver();
		}
	}

}
