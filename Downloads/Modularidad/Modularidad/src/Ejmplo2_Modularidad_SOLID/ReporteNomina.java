/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejmplo2_Modularidad_SOLID;

/**
 *
 * @author Usuario
 */
public class ReporteNomina {
    public void mostrar(Empleado e, double promedio, boolean aceptable) {
        System.out.println("Empleado: " + e.getNombre());
        System.out.println("Sueldo promedio: " + promedio);
        System.out.println("Estado: " + (aceptable ? "ACEPTABLE" : "BAJO"));
    }
}
