/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemplodry;

/**
 *
 * @author alexm
 */
public class CalculadoraDRY {
    // Método para realizar un cálculo general basado en un porcentaje
    public double calcular(double precio, double porcentaje) {
        return precio * porcentaje*3;
    }

    // Método para calcular el descuento usando el método calcular
    public double calcularDescuento(double precio) {
        return calcular(precio, 0.10);  // 10% de descuento
    }

    // Método para calcular el impuesto usando el método calcular
    public double calcularImpuesto(double precio) {
        return calcular(precio, 0.20);  // 20% de impuesto
    }
}
