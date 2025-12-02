/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class MainTugasNo6 {
    public static void main(String[] args) {

        int[] nilai = {80, 75, 90, 85, 70};

        TugasNo6 obj = new TugasNo6(nilai);

        TugasNo6 hasil = obj.hitungRata2();

        System.out.println("Rata-rata = " + hasil.getRata2());
    }
}
