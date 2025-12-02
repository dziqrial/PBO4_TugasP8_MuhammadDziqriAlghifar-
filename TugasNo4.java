/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class TugasNo4 {
    int harga, jumlah; 
    double diskon;

    public TugasNo4(int harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    
    public TugasNo4(int harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }
    public TugasNo4(int harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }
    
    double hitungTotal(){
        double total = harga * jumlah;
        double potongan = total * (diskon/100);
        
        return (total - potongan);
    }
    
    void tampil(){
        System.out.println("Harga: " + harga);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Diskon: " + diskon);
        System.out.println("Total: " + hitungTotal());
    }
    
    
    
    
}
