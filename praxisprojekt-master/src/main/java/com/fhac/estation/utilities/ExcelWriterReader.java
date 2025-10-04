package com.fhac.estation.utilities;

import com.fhac.estation.pojo.Ladesaule;
import com.fhac.estation.pojo.Netzanschluss;
import com.fhac.estation.pojo.ParkPlatz;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
import com.fhac.estation.pojo.Evse;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**Class to write Evse data to Excel**/
public class ExcelWriterReader {

    public static void writeEvse(ArrayList<Evse> list) throws IOException {
            try {
                FileInputStream inputStream = new FileInputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\EvseModels.xlsx");
                Workbook workbook = WorkbookFactory.create(inputStream);
                Sheet sheet = workbook.getSheetAt(0);
                int rowCount = sheet.getLastRowNum();

                for (Evse i : list) {
                    //System.out.println("rownum-before"+(rownum));
                    Row row = sheet.createRow(++rowCount);
                    //System.out.println("rownum-after"+(rownum));
                    row.createCell(0).setCellValue(i.getId());
                    row.createCell(1).setCellValue(i.getName());
                    row.createCell(2).setCellValue(i.getMengePhasen());
                    row.createCell(3).setCellValue(i.getStromStaerke());
                    row.createCell(4).setCellValue(i.getSteckerArt());
                    row.createCell(5).setCellValue(i.getMaximaleLadeleistung());
                    row.createCell(6).setCellValue(i.getStromtyp());
                    row.createCell(7).setCellValue(i.getLadeId());
                }

                //Autosize columns
                for (int i = 0; i < 4; i++) {
                    sheet.autoSizeColumn(i);
                }
                inputStream.close();
                FileOutputStream outputStream = new FileOutputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\EvseModels.xlsx");
                workbook.write(outputStream);
                workbook.close();
                outputStream.close();
                System.out.println("Completed");
            } catch (IOException | EncryptedDocumentException ex) {
                ex.printStackTrace();
            }
        }

    public static void writeLade(ArrayList<Ladesaule> list) throws IOException {

        try {
            FileInputStream inputStream = new FileInputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\LadeModels.xlsx");
            Workbook workbook = WorkbookFactory.create(inputStream);

            Sheet sheet = workbook.getSheetAt(0);

            int rowCount = sheet.getLastRowNum();

            for (Ladesaule i : list) {
                Row row = sheet.createRow(++rowCount);
                row.createCell(0).setCellValue(i.getiD());
                row.createCell(1).setCellValue(i.getModellName());
                row.createCell(2).setCellValue(i.getHersteller());
                row.createCell(3).setCellValue(i.getMengeEvse());
                row.createCell(4).setCellValue(i.getSimId());
                row.createCell(5).setCellValue(i.getParkId());
                row.createCell(6).setCellValue(i.getNetzId());

            }
            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\LadeModels.xlsx");
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            System.out.println("Completed");
        } catch (IOException | EncryptedDocumentException ex) {
            ex.printStackTrace();
        }
    }

    public static void writeNetz(ArrayList<Netzanschluss> list) throws IOException {
        try {
            FileInputStream inputStream = new FileInputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\NetzModels.xlsx");
            Workbook workbook = WorkbookFactory.create(inputStream);

            Sheet sheet = workbook.getSheetAt(0);

            int rowCount = sheet.getLastRowNum();

            for (Netzanschluss i : list) {
                Row row = sheet.createRow(++rowCount);
                row.createCell(0).setCellValue(i.getiD());
                row.createCell(1).setCellValue(i.getSimId());
            }
            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }
            inputStream.close();

            FileOutputStream outputStream = new FileOutputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\NetzModels.xlsx");
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            System.out.println("Completed");
        } catch (IOException | EncryptedDocumentException ex) {
            ex.printStackTrace();
        }
    }

    public static void writePark(ArrayList<ParkPlatz> list) throws IOException {
        try {
            FileInputStream inputStream = new FileInputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\" +
                    "fuer_Yassine\\fuer_Yassine\\Weiteres\\ParkModels1.xlsx");
            Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheetAt(0);

            int rowCount = sheet.getLastRowNum();

            for (ParkPlatz i : list) {
                Row row = sheet.createRow(++rowCount);
                row.createCell(0).setCellValue(i.getId());
                row.createCell(1).setCellValue(i.getName());
                row.createCell(2).setCellValue(i.getAnzahlPW());
                row.createCell(3).setCellValue(i.getCardType());
                row.createCell(4).setCellValue(i.getElektrifizierungsrate());
                row.createCell(5).setCellValue(i.getFaktor());
                row.createCell(6).setCellValue(i.getAnfang());
                row.createCell(7).setCellValue(i.getEnde());
                row.createCell(8).setCellValue(i.getBeschreibung());
                row.createCell(9).setCellValue(i.getSimId());
            }

            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }

            inputStream.close();
            FileOutputStream outputStream = new FileOutputStream("C:\\Users\\ramzi\\OneDrive\\Dokumente\\" +
                    "praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\ParkModels1.xlsx");
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            System.out.println("Completed");
        } catch (IOException | EncryptedDocumentException ex) {
            ex.printStackTrace();
        }
    }

    /**Function to read the different types of data depending on the path of the file**/
    public static List<String> read(String s, int rowLine) throws IOException {
        List<String> list = new ArrayList<>();
        FileInputStream fis = new FileInputStream(s);
        // creating workbook instance that refers to .xls file
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        //creating a Sheet object to retrieve the object
        XSSFSheet sheet = wb.getSheetAt(0);
        // Traversing over each row of XLSX file
        // For each row, iterate through each columns
        for (Row row : sheet) {
            Iterator<Cell> cellIterator = row.cellIterator();
            while (cellIterator.hasNext()) {
                Cell cell = cellIterator.next();
                if (cell.getColumnIndex() == rowLine) {
                    list.add(cell.toString());
                }
            }
        }
        list.remove(0);
        return list;

    }
}

