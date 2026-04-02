
package com.mycompany.veterinaria;

public class Perro extends Animal {
    
    private String raza; 
    private boolean vacunado; 
   
    public Perro (String nombre, int edad, double peso, String raza) {
        super(nombre ,edad, peso); // llama al constructor de Animal
        this.raza = raza; 
        this.vacunado = false; 
    }
    
    // Polimorfismo: implementa el método abstracto con su propio comportamiento
    @Override
    public String hacerSonido() {
        return "¡Guau!";
    }
    
    // Método propio de Perro
    public String jugar() {
        return getNombre() + " quiere jugar a buscar la pelota.";
    }
    
    // Getters
    public String getRaza() {
        return raza;
    }
    
    public boolean isVacunado() {
        return vacunado; 
    }
    
    public void setVacunado(boolean v) {
        this.vacunado = v; 
    }
    
}
