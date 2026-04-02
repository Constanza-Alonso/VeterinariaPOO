
package com.mycompany.veterinaria;
import java.util.ArrayList;
import java.util.List;

class Dueno {
    
    public String nombre; 
    public String telefono; 
    private List<Animal> mascotas; // el dueño tiene aniamles
    
    public Dueno(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono; 
        this.mascotas = new ArrayList<>();
    }
    
    public void agregarMascota(Animal animal) {
        mascotas.add(animal);
        animal.setDueno(this);
    }
    
    public void listarMascotas() {
        System.out.println("Mascotas de " + nombre + ":");
        for (Animal a : mascotas) {
            System.out.println(" " + a.descripcion()); 
        }
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public String getTelefono() {
        return telefono; 
    }
    
    public List<Animal> getMascotas() {
        return mascotas;
    }
}
