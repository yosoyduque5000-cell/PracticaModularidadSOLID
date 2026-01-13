/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularidad;

/**
 *
 * @author labesp
 */
public class VerificarAprobacion implements IVerificacionAprobacion{

    @Override
    public boolean verificarAprobacion(double promedio) {
        return promedio >= 14;
    }
    
}
