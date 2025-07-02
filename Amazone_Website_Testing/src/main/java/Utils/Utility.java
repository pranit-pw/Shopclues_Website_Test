package Utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Utility {
	
	//Method For Get Data From Excel
		public static String getDataFromExcelFile (String sheetName, int rowNum, int cellNum) throws Exception   {
			
			try
			{
			String path = "src\\test\\resources\\TestDataExcelFiles\\Amazone_Test_Data.xlsx";
			
			FileInputStream file = new FileInputStream(path);
			
			String data = WorkbookFactory.create(file).getSheet(sheetName).getRow(rowNum).getCell(cellNum)
					                                  .getStringCellValue();
			
			return data;	
			}
			
			catch(IllegalStateException e)
			{
				String path = "src\\test\\resources\\TestDataExcelFiles\\Amazone_Test_Data.xlsx";
				
				FileInputStream file = new FileInputStream(path);
				
				double value = WorkbookFactory.create(file).getSheet(sheetName).getRow(rowNum).getCell(cellNum)
						                      .getNumericCellValue();
				String data = Double.toString(value);
				return data;
			}
		}

}
