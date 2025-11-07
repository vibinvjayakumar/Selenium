package dataDriven_pack;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelFile {

	//apache poi libraries xssfworkbook
	XSSFWorkbook wb;
	XSSFSheet sheet;
	public ReadExcelFile(String excelpath)
	{
   try
	  {
	   //POI LIBRARY:4.1.2
   	//apache poi library files,in case of any exception it will throw exception so try used
	   File src=new File(excelpath);
	   FileInputStream fis=new FileInputStream(src);
	   wb=new XSSFWorkbook(fis);
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
}
	public String getData(int sheetnumber,int row,int column)
	{
		//actually fetching data
		sheet=wb.getSheetAt(sheetnumber);
		String data=sheet.getRow(row).getCell(column).getStringCellValue();
		return data;
}

	public int getRowCount(int sheetIndex)
	{
		int row=wb.getSheetAt(sheetIndex).getLastRowNum();
		//getLastRowNum;   getting value 1 because i have 2 rows
		row=row+1;
		return row;
	}		


}
