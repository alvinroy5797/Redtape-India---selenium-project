
	package utils;

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.ss.usermodel.DataFormatter;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class Excelutils 
	{
		//this method reads data from an excel sheet and returns it as a 2D object array(Object[][])	
		public static Object[][] getTestData(String filePath,String sheetName) throws IOException
		{
			FileInputStream fis = new FileInputStream(filePath);//read excel path
			XSSFWorkbook workbook = new XSSFWorkbook(fis);//get excel workbook
			XSSFSheet sheet = workbook.getSheet(sheetName);//to get the sheet
			
			int rows = sheet.getLastRowNum();//excluding header
			int cols = sheet.getRow(0).getLastCellNum();
			
			System.out.println(rows);
			System.out.println(cols);
			
			Object[][] data = new Object[rows][cols];//create 2d object array,it can store multiple rows and columns
			DataFormatter formatter = new DataFormatter();//converts all cell values to string format ie formatter is used to fetch values as exactly in excel eg:1234 is retrieved as 1234.0 formatter is used to prevent this and retrieve 1234
			
			for(int i=1;i<=rows;i++)//starts from 1 (skip header)
			{
				for(int j = 0;j<cols;j++)
				{
					data[i-1][j]=formatter.formatCellValue(sheet.getRow(i).getCell(j));
					
				}
			}
			
			workbook.close();
			fis.close();
			return data;
			
		}
	}



