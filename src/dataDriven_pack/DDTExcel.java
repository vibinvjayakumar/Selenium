package dataDriven_pack;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DDTExcel {
	
	@Test(dataProvider="testdata")
	public void DemoProject(String username,String password) throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.guru99.com/test/newtours/");
	     driver.findElement(By.name("userName")).sendKeys(username);
	     driver.findElement(By.name("password")).sendKeys(password);
	     driver.findElement(By.name("submit")).click();
	     Thread.sleep(3000);
	        driver.quit();
	}
	
	@DataProvider(name="testdata")
	 
	public Object[][] TestDataFeed()
	{
		ReadExcelFile config = new ReadExcelFile("C:\\Users\\VibinVijayakumar\\Downloads\\images\\excelsample.xlsx");
		int rows=config.getRowCount(0);
 
 
	Object[][] credentials=new Object[rows][2];
 
	for(int i=0;i<rows;i++)
	{
		credentials[i][0]=config.getData(0,i,0); 
		credentials[i][1]=config.getData(0,i,1);
	}
	return credentials;


	}
	
}
