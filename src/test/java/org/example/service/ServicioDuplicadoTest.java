package org.example.service;

import org.example.model.Contacto;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas unitarias para ServicioDuplicado.
 */
public class ServicioDuplicadoTest {

    @Test
    void testFindDuplicates() {
        Contacto c1 = new Contacto(1,"Juan","Perez", "juan@mail.com", "12345","");
        Contacto c2 = new Contacto(2,"Juan","Perez", "juan@mail.com", "67890","");
        Contacto c3 = new Contacto(3,"Maria","Lopez", "maria@mail.com", "99999","");

        List<Contacto> contacts = Arrays.asList(c1, c2, c3);

        ServicioDuplicado service = new ServicioDuplicado();
        service.findPotentialDuplicates(contacts);

        double score = serviceTestHelper(c1, c2);
        assertTrue(score > 0.6, "c1 y c2 deberían ser considerados duplicados");
    }

    // Método auxiliar para probar calculateSimilarity
    private double serviceTestHelper(Contacto c1, Contacto c2) {
        ServicioDuplicado service = new ServicioDuplicado();
        try {
            var method = ServicioDuplicado.class.getDeclaredMethod("calculateSimilarity", Contacto.class, Contacto.class);
            method.setAccessible(true);
            return (double) method.invoke(service, c1, c2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}