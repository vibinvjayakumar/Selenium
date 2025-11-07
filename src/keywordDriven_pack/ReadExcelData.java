package keywordDriven_pack;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	private static XSSFSheet Excelisheet;
	private static XSSFWorkbook Exceliworkbook;
	private static XSSFCell Cell;
	public static void setExcelFile(String Path,String SheetName) throws IOException
	{
		FileInputStream  Excelfile=new FileInputStream(Path);
		Exceliworkbook=new XSSFWorkbook(Excelfile);
		Excelisheet=Exceliworkbook.getSheet(SheetName);
	}
	public static String getCellData(int rowNum,int column)
	{
		Cell=Excelisheet.getRow(rowNum).getCell(column);
		String CellData=Cell.getStringCellValue();
		return CellData;
			}

}
