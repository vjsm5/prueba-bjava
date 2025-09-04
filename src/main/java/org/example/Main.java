package org.example;

import org.example.model.Contacto;
import org.example.service.ServicioDuplicado;
import org.example.util.LectorExcel;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Proyecto de detección de contactos duplicados ===");

        String excelPath = "src/main/resources/Code Assessment - Find Duplicates Input.xlsx";
        LectorExcel reader = new LectorExcel();
        List<Contacto> contacts = reader.readContactsFromExcel(excelPath);

        ServicioDuplicado service = new ServicioDuplicado();
        service.findPotentialDuplicates(contacts);

        System.out.println("Proceso terminado.");
    }
}