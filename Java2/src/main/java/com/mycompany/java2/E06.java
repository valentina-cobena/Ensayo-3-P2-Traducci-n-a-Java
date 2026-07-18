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
public class E06 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] matriz=new int[3][4];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Ingrese un número: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matriz:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
