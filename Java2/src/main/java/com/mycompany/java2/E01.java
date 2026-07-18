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
public class E01 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numeros=new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese un número: ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("\nValores almacenados:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}
