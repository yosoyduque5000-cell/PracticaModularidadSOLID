/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modularidad;

import java.util.Scanner;

/**
 *
 * @author labesp
 */
public class Modularidad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese la cantidad de notas a registrar: ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }
    
        Estudiante estudiante = new Estudiante(nombre, notas);
        CalculoAcademico calculo = new CalculoAcademico();
        VerificarAprobacion aprobar = new VerificarAprobacion();
        PuntoExtra puntoE = new PuntoExtra();
        
        double promedio = calculo.calcularPromedio(estudiante.notas);
        boolean aprobado = aprobar.verificarAprobacion(promedio);
        double extra = puntoE.puntoExtra(promedio);
        
        System.out.println("Decea aplicar el punto extra: ");
        int op = sc.nextInt();
        
        if (op==1) {
            Reporte.mostrar(estudiante, extra, aprobado);
        }else {
            Reporte.mostrar(estudiante, promedio, aprobado);
        }
        sc.close();
    }
}

