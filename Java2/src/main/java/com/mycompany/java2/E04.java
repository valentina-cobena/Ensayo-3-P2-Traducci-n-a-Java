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
public class E04 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numeros=new int[20];
        int pares = 0;
        int impares = 0;
        int sumaPares = 0;
        int sumaImpares = 0;
        for (int i = 0; i < 20; i++) {
            System.out.print("Ingrese un número: ");
            numeros[i] = sc.nextInt();
            if (numeros[i] % 2 == 0) {
                pares++;
                sumaPares += numeros[i];
            } else {
                impares++;
                sumaImpares += numeros[i];
            }
        }
        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
        System.out.println("Suma pares: " + sumaPares);
        System.out.println("Suma impares: " + sumaImpares);
    }
}
