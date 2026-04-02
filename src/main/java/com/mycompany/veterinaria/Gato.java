
package com.mycompany.veterinaria;


public class Gato extends Animal {
    private boolean esIndoor; 
    
    public Gato(String nombre, int edad, double peso, boolean esIndoor) {
        super(nombre, edad, peso);
        this.esIndoor = esIndoor; 
    }
    
    // Polimorfismo: distinto comportamiento para el mismo método
    @Override
    public String hacerSonido() {
        return "¡Miau!";
    }
    
    // Método propio de Gato
    public String ronronear() {
        return getNombre() + " ronronea tranquilamente.";
    }
    
    public boolean isesIndoor() {
        return esIndoor;
    }
    
}

