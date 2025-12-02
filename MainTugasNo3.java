/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

import java.util.Scanner;


public class MainTugasNo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai: ");
        int nil = sc.nextInt();
        
        TugasNo3 nilai = new TugasNo3(nil);
        
        System.out.println("Bilangan Biner dari " + nil + " = " + nilai.konversiBiner());
    }
}
