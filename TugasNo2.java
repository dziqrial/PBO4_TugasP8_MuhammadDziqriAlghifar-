/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class TugasNo2 {
    int nilai;
    int pangkat;

    public TugasNo2(int nilai, int pangkat) {
        this.nilai = nilai;
        this.pangkat = pangkat;
    }

    
    
    int hitungPangkat(){
        int hasil = 1;
        
        for (int i = 1; i <= pangkat; i++) {
            hasil *= nilai;
        }
        return hasil;
    }
}
