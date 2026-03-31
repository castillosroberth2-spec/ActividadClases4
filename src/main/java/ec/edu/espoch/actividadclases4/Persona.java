/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.actividadclases4;

/**
 *
 * @author RYZEN 7
 */
public class Persona {
        
    public String nombre;
    public String cedula;
    public String apellido;
    public Dias diaNacimiento;
    
    public void imprimir(){
        
        System.out.println("Nombre"+ nombre);
        System.out.println("Apellido"+ apellido);
        System.out.println("Cedula"+ cedula);
    }
    
    public String  mostrar (){
        
        String datos=" " + nombre +"," + apellido + ";" + cedula + "," + diaNacimiento;
        
        return datos;
    }
    
    public void imprimirNombre(Persona persona, int edad){
        
        System.out.println("Hola soy" + persona.nombre + "y conozco a" + nombre + " que tiene " + edad);   
    }
}
    
