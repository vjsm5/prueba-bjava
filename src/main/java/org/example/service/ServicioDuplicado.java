package org.example.service;

import org.example.model.Contacto;

import java.util.List;

/**
 * Lógica para identificar contactos potencialmente duplicados.
 */
public class ServicioDuplicado {

    /**
     * Encuentra posibles duplicados en una lista de contactos
     */
    public void findPotentialDuplicates(List<Contacto> contacts) {
        System.out.println("Buscando duplicados...");

        for (int i = 0; i < contacts.size(); i++) {
            for (int j = i + 1; j < contacts.size(); j++) {
                Contacto c1 = contacts.get(i);
                Contacto c2 = contacts.get(j);

                double score = calculateSimilarity(c1, c2);
                if (score > 0.6) { // umbral de similitud
                    System.out.printf("Posible duplicado: %s <-> %s (score=%.2f)%n",
                            c1.getName(), c2.getName(), score);
                }
            }
        }
    }

    /**
     * Calcula la similitud entre dos contactos
     */
    private double calculateSimilarity(Contacto c1, Contacto c2) {
        double score = 0.0;

        if (c1.getName().equalsIgnoreCase(c2.getEmail())) {
        }
        if (c1.getName().equalsIgnoreCase(c2.getName())) {
        }
        return Math.min(score, 1.0);
    }
}