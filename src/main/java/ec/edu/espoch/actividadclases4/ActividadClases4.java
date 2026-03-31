/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.actividadclases4;

/**
 *
 * @author RYZEN 7
 */
public class ActividadClases4 {

    public static void main(String[] args) {
        
        Persona persona1 = new Persona();
        persona1.nombre="Pedro";
        persona1.apellido="Manchay";
        persona1.cedula="22200331151";
        persona1.diaNacimiento=Dias.MARTES;
        
        Persona persona2 = new Persona();
        persona2.nombre="Juan";
        persona2.apellido="Gaspar";
        persona2.cedula="2204303031";
        persona2.diaNacimiento=Dias.MIERCOLES;
        
        Persona persona3 = new Persona();
        persona3.nombre="Betsi";
        persona3.apellido="Moreno";
        persona3.cedula="2239348843";
        persona3.diaNacimiento=Dias.DOMINGO;
        
        System.out.println("Datos de la persona 1");
        persona1.imprimir();
        
        System.out.println("Datos de la persona 2");
        persona2.imprimir();
        
        System.out.println("Datos de la persona 3");
        persona3.imprimir();
        
        String contenidoMostrar=persona1.mostrar();
        System.out.println(contenidoMostrar);
        
        String contenidoMostrar2=persona2.mostrar();
        System.out.println(contenidoMostrar2);
        
        String contenidoMostrar3=persona3.mostrar();
        System.out.println(contenidoMostrar3);
        
        personas1.imprimirNombre(persona: persona2,edad: 30);
    }
}
