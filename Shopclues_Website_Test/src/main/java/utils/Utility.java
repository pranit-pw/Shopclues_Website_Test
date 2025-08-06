package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;

 

public class Utility {
	
	
	// Method to get data from Excel sheet
	public static String getDataFromExcelSheet(String sheetName, int rowNum, int cellNum) throws Exception {
		
		try
		{
			String path = "src//test//resources//TestDataExcelFile//Shopclues.com_TestCases.xlsx";
			
			FileInputStream file = new FileInputStream(path);
			
			String data = WorkbookFactory.create(file).getSheet(sheetName).getRow(rowNum).getCell(cellNum)
					                                  .getStringCellValue();
			return data;
		}
		catch (IllegalStateException e)
		{
            String path = "src//test//resources//TestDataExcelFile//Shopclues.com_TestCases.xlsx";
			
			FileInputStream file = new FileInputStream(path);
			
			double value = WorkbookFactory.create(file).getSheet(sheetName).getRow(rowNum).getCell(cellNum)
					                                  .getNumericCellValue();
			String data = Double.toString(value);
			return data;
		}
		
	}
	
	
	
	
	// Create POM object
	private WebDriver driver;
//	private static Actions action;
	
	
	
	// Method to scroll window
	public void scrollWindow(String pixel) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript(pixel);
	}
	

	
	
//	// Method for perform mouse action
//	public static void moveToElement(WebElement element) {	
//		 action = new Actions(driver);
//	     action.moveToElement(element).perform();
//    }
	
	
	
	
}
