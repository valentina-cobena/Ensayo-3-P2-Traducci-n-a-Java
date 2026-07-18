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
public class E05 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numeros=new int[12];
        for (int i = 0; i < 12; i++) {
            System.out.print("Ingrese un número positivo: ");
            numeros[i] = sc.nextInt();
            numeros[i] = numeros[i] + i;
        }
        System.out.println("Arreglo:");
        for (int i = 0; i < 12; i++) {
            System.out.println(numeros[i]);
        }
    }
}
