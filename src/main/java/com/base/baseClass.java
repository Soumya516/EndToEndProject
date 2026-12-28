package com.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class baseClass {
	public static WebDriver driver;
	Properties prop;
	public void launchApplication() throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\sonyg\\eclipse-workspace\\project1\\src\\test\\resources\\property\\config.properties");
		prop=new Properties();
		prop.load(fis);
		
	try {
		if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(prop.getProperty("browser").equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(prop.getProperty("url"));
	}
	catch(Exception e) {
		System.out.println("browser didnt launch");
	}
	}
	public void teardown() {
		driver.quit();
	}
}
