/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clase;

/**
 *
 * @author rugi2
 */
public class Alumne {
  
    private String nombre;
    private String apellido;
    private int edad;
    private String cur;

    public String getCur() {
        return cur;
    }
    

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }
    
    private String dni;

    public Alumne(String nombre, String apellido, int edad, String cur,String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.cur = cur;
        this.dni = dni;
    }

    
    @Override
    public String toString() {
        return nombre + "," + apellido + "," + edad + "," +cur+ ","+ dni;
    }

    
    public String getDni() { return dni; }
  
}
