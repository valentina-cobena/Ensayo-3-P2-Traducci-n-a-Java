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
public class E07 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] matriz=new int[4][4];
        int suma = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Ingrese un número: ");
                matriz[i][j] = sc.nextInt();
                suma += matriz[i][j];
            }
        }
        System.out.println("Suma total = " + suma);
    }
}
