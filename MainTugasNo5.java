/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class MainTugasNo5 {
    public static void main(String[] args) {

        TugasNo5 luar = new TugasNo5(10, 5);
        TugasNo5 dalam = new TugasNo5(8, 4);

        int hasil = luar.hitungLuasHitam(dalam);

        System.out.println("Luas bidang hitam = " + hasil);
    }
}
