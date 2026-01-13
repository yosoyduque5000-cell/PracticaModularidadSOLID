/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejmplo2_Modularidad_SOLID;

/**
 *
 * @author Usuario
 */
public class Empleado {
    
    private String nombre;
    private double[] sueldos;

    public Empleado(String nombre, double[] sueldos) {
        this.nombre = nombre;
        this.sueldos = sueldos;
    }

    public String getNombre() {
        return nombre;
    }

    public double[] getSueldos() {
        return sueldos;
    }
}
