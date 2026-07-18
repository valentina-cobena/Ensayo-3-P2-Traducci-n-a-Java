/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java2;

import java.util.Scanner;

/**
 *
 * @author Valentina Marie Cobeña Zea
 */
public class E02 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double[] numeros=new double[10];
        double suma = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese un número: ");
            numeros[i] = sc.nextDouble();
            suma += numeros[i];
        }
        double promedio = suma / 10;
        System.out.println("Suma = " + suma);
        System.out.println("Promedio = " + promedio);
    }
}
