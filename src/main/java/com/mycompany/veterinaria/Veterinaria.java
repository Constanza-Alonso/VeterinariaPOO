
package com.mycompany.veterinaria;
import java.util.ArrayList;
import java.util.List;

public class Veterinaria {

   private String nombre; 
   private List<Dueno> duenos; 
   private List<Consulta> consultas; 
   
   // Constructor
   public Veterinaria(String nombre) {
       this.nombre = nombre; 
       this.duenos = new ArrayList<>();
       this.consultas = new ArrayList<>();
   }
   
   public void registrarDueno(Dueno d) {
       duenos.add(d);
       System.out.println("Dueño registrado: " + d.getNombre());
   }
   
   public Consulta agendarConsulta(Animal animal, String motivo, double costo) {
       Consulta c = new Consulta(animal, motivo, costo);
       consultas.add(c);
       System.out.println("Consulta agendada: " + c.generarRecibo());
       return c;
   }
   
   public void reporteGeneral() {
       double total = 0; 
       for (Consulta c : consultas) {
           total += c.getCosto();
       }
       
       System.out.println("\n=== Reporte — " + nombre + " ===");
        System.out.println("Dueños registrados : " + duenos.size());
        System.out.println("Consultas atendidas: " + consultas.size());
        System.out.println("Total recaudado    : $" + String.format("%.2f", total));
   }
 }
