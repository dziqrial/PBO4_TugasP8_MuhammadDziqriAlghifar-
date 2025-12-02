/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

import java.util.Scanner;

/**
 *
 * @author Acer
 */
public class MainTugasNo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan nilai: ");
        int n = sc.nextInt();
        TugasNo1 nil = new TugasNo1(n);
        System.out.println("Faktorial dari " + n + " = " + nil.hitungFaktorial());
    }
}
