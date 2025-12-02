/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

import java.util.Scanner;


public class MainTugasNo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();
        System.out.print("Masukkan pangkat: ");
        int pangkat = sc.nextInt();
        
        TugasNo2 nil = new TugasNo2(angka, pangkat);
        System.out.println("Hasil dari " + angka + "^" + pangkat + " = " + nil.hitungPangkat());
    }
}
