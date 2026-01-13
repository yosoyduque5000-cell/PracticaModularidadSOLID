/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejmplo2_Modularidad_SOLID;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejemplo2_modularidad_solid {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);

        // Solicita el nombre del empleado
        System.out.print("Ingrese el nombre del empleado: ");
        String nombre = sc.nextLine();

        // Solicita la cantidad de sueldos
        System.out.print("Ingrese la cantidad de sueldos: ");
        int n = sc.nextInt();

        // Crea el arreglo de sueldos
        double[] sueldos = new double[n];

        // Llena el arreglo
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el sueldo " + (i + 1) + ": ");
            sueldos[i] = sc.nextDouble();
        }

        // Se crea el objeto Empleado
        Empleado emp = new Empleado(nombre, sueldos);

        // Se crean los objetos que manejan la lógica
        NominaService nomina = new NominaBasica();
        BonoNomina bono = new BonoNomina();
        ReporteNomina reporte = new ReporteNomina();

        // Se calcula el promedio
        double promedio = nomina.calcularPromedio(emp.getSueldos());

        // Se evalúa si es aceptable
        boolean aceptable = nomina.sueldoAceptable(promedio);

        // Se pregunta si desea aplicar bono
        System.out.print("Desea aplicar bono: (1=Si / 0=No): ");
        int op = sc.nextInt();

        if (op == 1) {
            promedio = bono.aplicarBono(promedio);
        }

        // Se muestra el reporte final
        reporte.mostrar(emp, promedio, aceptable);

        sc.close();
    }
    
}
