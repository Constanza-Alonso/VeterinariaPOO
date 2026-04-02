
package com.mycompany.veterinaria;
import java.time.LocalDate;

public class Consulta {
    
    private Animal animal; 
    private String motivo; 
    private String fecha; 
    private double costo;
    
    // Constructor
    public Consulta(Animal animal, String motivo, double costo) {
        this.animal = animal;
        this.motivo = motivo; 
        this.costo = costo;
        this.fecha = LocalDate.now().toString();
    }
    
    public String generarRecibo() {
        return "Recibo " + fecha
        + " | " + animal.getNombre()
        + " | " + motivo
        + " | $" + String.format("%.2f", costo); 
    }
    
    public double getCosto() {
        return costo; 
    }
    
    public Animal getAnimal() {
        return animal;
    }
    
    public String getMotivo() {
        return motivo; 
    }
}

