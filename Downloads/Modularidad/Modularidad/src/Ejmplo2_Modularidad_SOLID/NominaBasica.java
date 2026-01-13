/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejmplo2_Modularidad_SOLID;

/**
 *
 * @author Usuario
 */
// Implementación de la interfaz NominaService
public class NominaBasica implements NominaService {

    @Override
    public double calcularPromedio(double[] sueldos) {
        double suma = 0;
        for (double s : sueldos) {
            suma += s;
        }
        return suma / sueldos.length;
    }

    @Override
    public boolean sueldoAceptable(double promedio) {
        return promedio >= 500;
    }
}
