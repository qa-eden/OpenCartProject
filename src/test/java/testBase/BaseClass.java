package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hpsf.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters; 

public class BaseClass {
		
			public static WebDriver driver;
			public Logger logger;
			public Properties p;
			
			
			@BeforeClass(groups= {"Sanity","Master","Regression","Datadriven"})
			@Parameters({"os","browser"})
			public void setup(String os, String br) throws IOException 
			{
				
				// Loading config.properties file
				FileReader file=new FileReader("./src//test//resources//config.properties");
				p=new Properties();
				p.load(file);
				
				logger=LogManager.getLogger(this.getClass());		
				
				// For Remote Execution
				if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
				{
					DesiredCapabilities capabilities=new DesiredCapabilities();
					
					// os
					if(os.equalsIgnoreCase("windows"))
					{
						capabilities.setPlatform(Platform.WIN10);
					} else if(os.equalsIgnoreCase("mac"))
					{
						capabilities.setPlatform(Platform.MAC);
					} else
					{
						System.out.println("No Matching OS");
						return;
					}
										
					//browser
					switch(br.toLowerCase())
					{
					case "chrome": capabilities.setBrowserName("chrome");break;
					case "edge": capabilities.setBrowserName("MicrosoftEdge");break;
					default: System.out.println("No Matching Browser"); return;
					}
					
					driver=new RemoteWebDriver(new URL("http://192.168.0.119:4444/wd/hub"), capabilities);
				}
				// For Local Execution
				if(p.getProperty("execution_env").equalsIgnoreCase("local"))
				{
					switch(br.toLowerCase())
					{
					case "chrome" : driver=new ChromeDriver();break;
					case "edge" : driver=new EdgeDriver();break;
					case "firefox" : driver=new FirefoxDriver();break;
					default : System.out.println("Invalid Browser..."); return;
					}
				}
					
				driver.manage().deleteAllCookies();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
				driver.get(p.getProperty("appURL")); // Reading url from properties
				driver.manage().window().maximize(); 
			}
			
			@AfterClass(groups= {"Sanity","Master","Regression","Datadriven"})
			public void tearDown()
			{
				driver.quit();
			}
			
			// Beginning of  User-defined Function.
			@SuppressWarnings("deprecation")
			public String randomString()
			{
				String generatedstring=RandomStringUtils.randomAlphabetic(7);
				return generatedstring;
				
			}
			
			public String randomNumber()
			{
				String generatednumber=RandomStringUtils.randomNumeric(10);
				return generatednumber;
			}
			// End of User Defined Functions
			
			
			public String captureScreen(String tname)
			{
				String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
				File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
				
				String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+timeStamp;
				File targetFile=new File(targetFilePath);
				sourceFile.renameTo(targetFile);
				return targetFilePath;
				
				
			}
			
}
