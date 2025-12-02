/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class TugasNo5 {
    private int panjang;
    private int lebar;

    public TugasNo5(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public int hitungLuas() {
        return panjang * lebar;
    }

    // method yang menerima objek sebagai parameter
    public int hitungLuasHitam(TugasNo5 dalam) {
        return this.hitungLuas() - dalam.hitungLuas();
    }
}
