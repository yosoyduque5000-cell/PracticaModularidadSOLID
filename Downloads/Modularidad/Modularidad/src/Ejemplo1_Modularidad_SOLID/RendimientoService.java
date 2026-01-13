/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Ejemplo1_Modularidad_SOLID;

/**
 *
 * @author Usuario
 */
// Interfaz que define el comportamiento del cálculo de rendimiento
// Esto permite que el sistema sea extensible (Open/Closed)
public interface RendimientoService {
    double calcularPromedio(double[] marcas);
    boolean rendimientoAlto(double promedio);
}
