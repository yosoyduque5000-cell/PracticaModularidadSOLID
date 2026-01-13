/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Ejmplo2_Modularidad_SOLID;

/**
 *
 * @author Usuario
 */
// Interfaz que define las operaciones de nómina
// Permite extender sin modificar código existente
public interface NominaService {
    double calcularPromedio(double[] sueldos);
    boolean sueldoAceptable(double promedio);
}
