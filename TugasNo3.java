/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class TugasNo3 {
    int angka;

    public TugasNo3(int angka) {
        this.angka = angka;
    }
    
    String konversiBiner(){
        return Integer.toBinaryString(angka);
        //fungsi bawaan java, biar cepet aja hehe
    }
}
