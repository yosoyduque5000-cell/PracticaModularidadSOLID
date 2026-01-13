/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejemplo1_Modularidad_SOLID;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ejemplo1_modularidad_solid {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del deportista: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese la cantidad de marcas: ");
        int n = sc.nextInt();

        double[] marcas = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la marca " + (i + 1) + ": ");
            marcas[i] = sc.nextDouble();
        }

        Deportista dep = new Deportista(nombre, marcas);
        RendimientoService rendimiento = new RendimientoBasico();
        MejoraRendimiento mejora = new MejoraRendimiento();
        ReporteRendimiento reporte = new ReporteRendimiento();

        double promedio = rendimiento.calcularPromedio(dep.getMarcas());
        boolean alto = rendimiento.rendimientoAlto(promedio);
        
        System.out.print("Desea aplicar mejora: (1=Si / 0=No): ");
        int op = sc.nextInt();

        if (op == 1) {
            promedio = mejora.aplicarMejora(promedio);
        }

        reporte.mostrar(dep, promedio, alto);
        sc.close();
    }
    
}
