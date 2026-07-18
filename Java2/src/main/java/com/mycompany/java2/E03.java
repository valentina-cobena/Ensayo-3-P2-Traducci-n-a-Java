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
public class E03 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numeros=new int[15];
        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese un número: ");
            numeros[i] = sc.nextInt();
        }
        int mayor = numeros[0];
        int menor = numeros[0];
        int posMayor = 0;
        int posMenor = 0;
        for (int i = 1; i < 15; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }
        System.out.println("==RESULTADOS==");
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        System.out.println("Posición del mayor: " + (posMayor + 1));
        System.out.println("Posición del menor: " + (posMenor + 1));

        sc.close();
    }
}
