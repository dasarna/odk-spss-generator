/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import static org.apache.poi.ss.usermodel.CellType.BOOLEAN;
import static org.apache.poi.ss.usermodel.CellType.FORMULA;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;
import static org.apache.poi.ss.usermodel.CellType.STRING;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author dasarna
 */
public class XLSForm {
    private List<Map<String, String>> surveyData;
    private List<Map<String, String>> choicesData;
    private List<Map<String, String>> settingsData;
    
    public XLSForm(String filePath) throws FileNotFoundException, IOException {
        // Load the XLSForm (Excel file)
        FileInputStream fileInputStream = new FileInputStream(new File(filePath));
        Workbook workbook = new XSSFWorkbook(fileInputStream);
        
        // Read the sheets: survey, choices, and settings
        this.surveyData = readSheet(workbook, "survey");
        this.choicesData = readSheet(workbook, "choices");
        this.settingsData = readSheet(workbook, "settings");
        
        // Close the workbook and input stream
        workbook.close();
        fileInputStream.close();
    }
    
    private List<Map<String, String>> readSheet(Workbook workbook, String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        List<Map<String, String>> sheetData = new ArrayList<>();

        if (sheet == null) {
            System.out.println("Sheet " + sheetName + " not found!");
            return sheetData;
        }

        Iterator<Row> rowIterator = sheet.iterator();
        Row headerRow = rowIterator.next();  // Assume first row is the header
        List<String> headers = new ArrayList<>();

        // Read the headers
        for (Cell cell : headerRow) {
            headers.add(cell.getStringCellValue());
        }

        // Read the data rows
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Map<String, String> rowData = new HashMap<>();
            
            for (int i = 0; i < headers.size(); i++) {
                Cell cell = row.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                rowData.put(headers.get(i), getCellValueAsString(cell));
            }
            sheetData.add(rowData);
        }
        return sheetData;
    }
    
    private String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
    
    /**
     * Display the data stored in the list of maps.
     */
    public void displaySurveyData() {
        for (Map<String, String> row : this.surveyData) {
            System.out.println(row);
        }
    }
    
    public void displayChoicesData() {
        for (Map<String, String> row : this.choicesData) {
            System.out.println(row);
        }
    }
    
    public void displaySettingsData() {
        for (Map<String, String> row : this.settingsData) {
            System.out.println(row);
        }
    }

    /**
     * @return the surveyData
     */
    public List<Map<String, String>> getSurveyData() {
        return surveyData;
    }

    /**
     * @return the choicesData
     */
    public List<Map<String, String>> getChoicesData() {
        return choicesData;
    }

    /**
     * @return the settingsData
     */
    public List<Map<String, String>> getSettingsData() {
        return settingsData;
    }    
    
}
