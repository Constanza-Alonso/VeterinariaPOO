
package com.mycompany.veterinaria;


public class Main {
    
     public static void main(String[] args) {
         
        // Instanciar la veterinaria
        Veterinaria vet = new Veterinaria("Patitas Felices");
         
        // Crear duenos
        Dueno ana = new Dueno("Ana García", "261-111-2233");
        Dueno luis = new Dueno("Luis Pérez", "261-444-5566");
         
        // Crear animales
        Perro rex = new Perro("Rex",   3, 12.5, "Labrador");
        Gato  michi = new Gato ("Michi", 5,  4.2, true);
        Perro toby  = new Perro("Toby",  1,  3.8, "Beagle");
        
        // Asociar mascotas a duenos
        ana.agregarMascota(rex);
        ana.agregarMascota(michi);
        luis.agregarMascota(toby);
        
        System.out.println("=== Lista de animales ===");
        Animal[] animales = { rex, michi, toby };
        for (Animal a : animales) {
             System.out.println(a.descripcion());
        }
        
        System.out.println("\n=== Métodos propios ===");
        System.out.println(rex.jugar());
        System.out.println(michi.ronronear());
         
        System.out.println("\n=== Encapsulamiento ===");
        rex.setPeso(13.0);
        System.out.println("Peso actualizado de Rex: " + rex.getPeso() + " kg");
        try {
            rex.setPeso(-5);
        } catch (IllegalArgumentException e) {
             System.out.println("Error esperado: " + e.getMessage());
        }
        
        // Listar mascotas de cada dueño
        System.out.println("\n=== Mascotas por dueño ===");
        ana.listarMascotas();
        luis.listarMascotas();
        
        // Registrar dueños y agendar consultas
        vet.registrarDueno(ana);
        vet.registrarDueno(luis);
        
        System.out.println("\n=== Consultas ===");
        vet.agendarConsulta(rex,   "Control anual",      3500);
        vet.agendarConsulta(michi, "Revisión dental",    4200);
        vet.agendarConsulta(toby,  "Vacuna antirrábica", 2800);

        // Reporte final
        vet.reporteGeneral();
     }
    
}
