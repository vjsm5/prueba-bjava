package org.example.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.model.Contacto;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que se encarga de leer contactos desde un archivo Excel
 */
public class LectorExcel {

    public List<Contacto> readContactsFromExcel(String filePath) {
        List<Contacto> contacts = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                // Saltar encabezado
                if (row.getRowNum() == 0) continue;

                String name = getCellValue(row.getCell(0));
                String email = getCellValue(row.getCell(1));
                String phone = getCellValue(row.getCell(2));

                contacts.add(new Contact(name, email, phone));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return contacts;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            default -> "";
        };
    }
}