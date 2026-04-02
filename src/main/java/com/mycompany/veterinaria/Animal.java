
package com.mycompany.veterinaria;


public abstract class Animal {
    
    // Encapsulamiento: atributos privados/protegidos
    private String nombre;
    private int edad;
    private double peso;      
    protected Dueno dueno;
    
    // Constructor
    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre; 
        this.edad = edad; 
        this.peso = peso; 
    } 
    
    // Método abstracto → obliga a las subclases a implementarlo (polimorfismo)
    public abstract String hacerSonido(); 
    
    // Método concreto que usa el método abstracto (polimorfismo en acción)
    public String descripcion() {
        return nombre + " | " + edad + " | " + peso + " Kg | " + hacerSonido();
    }
    
    // Getters y Setters (encapsulamiento)
    public String getNombre() { 
        return nombre; 
    }
    
    public int getEdad() {
        return edad;
    }
    
    public double getPeso() {
        return peso; 
    }
    
    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser positivo.");
        }
        this.peso = peso;
    }
    
    public Dueno getDueno() {
        return dueno; 
    }
    
    public void setDueno(Dueno d) {
        this.dueno = d;
    }
}
