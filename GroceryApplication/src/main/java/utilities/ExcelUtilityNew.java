package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilityNew {
	static FileInputStream f;//to read details from file- inbuilt class
	  static XSSFWorkbook wb;//to fetch details from workbook, apache.class -library
	  static XSSFSheet sh;//to fetch data from sheet , apche.class-library
	  
	  public static String getStringData(int a,int b,String sheet) throws 
	IOException
	  {
	    //assigning the file path to variable
	    f=new FileInputStream("C:\\Users\\Jude\\OneDrive\\Desktop\\ANN\\java prgm_obsqura\\GroceryApplication\\src\\test\\resources\\newusersadd.xlsx");
	    //assigning the workbook variable from file
	    wb= new XSSFWorkbook(f);
	    //assigning sheet value from workbook, getSheet will take the data from given sheet
	    sh=wb.getSheet(sheet);
	    //to read row wise data
	    XSSFRow r =sh.getRow(a);
	    //to read data from cell
	    XSSFCell c = r.getCell(b);
	    //return the value from c
	    return c.getStringCellValue();
	  }
	  public static String getIntergerData(int a, int b, String sheet) throws IOException {
	    f=new FileInputStream("C:\\Users\\Jude\\OneDrive\\Desktop\\ANN\\java prgm_obsqura\\GroceryApplication\\src\\test\\resources\\newusersadd.xlsx");
	    wb=new XSSFWorkbook(f);
	    sh=wb.getSheet(sheet);
	    XSSFRow r=sh.getRow(a);
	    XSSFCell c=r.getCell(b);
	    int j =(int)c.getNumericCellValue();
	    return String.valueOf(j);
	  }


}
