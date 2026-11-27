package ExcelUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public Map<String,String> getExcelData() throws IOException {
		// TODO Auto-generated method stub
		//location
		Map<String,String> datarow = new HashMap<>();
		String path = ".//Resources//TestData.xlsx//";
		//read fileinputstream
		FileInputStream file = new FileInputStream(path);
		//workbook
		XSSFWorkbook wb = new XSSFWorkbook(file);
		//worksheet
		XSSFSheet sheet = wb.getSheetAt(0);
		//rows
		XSSFRow row = sheet.getRow(2);
		//cell
		XSSFCell cellUserName = row.getCell(0);
		System.out.println(cellUserName.getNumericCellValue());
		DataFormatter dataformatter = new DataFormatter();
		System.out.println(dataformatter.formatCellValue(cellUserName));
		XSSFCell cellPassword = row.getCell(1);
		System.out.println(cellPassword.getStringCellValue());
		
		String username = dataformatter.formatCellValue(cellUserName);
		String Password = dataformatter.formatCellValue(cellPassword);
		datarow.put("username", username);
		datarow.put("password", Password);
		return datarow;
	}

}
