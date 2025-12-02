/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class TugasNo6 {
    private int[] data;
    private double rata2;

    public TugasNo6(int[] data) {
        this.data = data;
    }

    public TugasNo6 hitungRata2() {
        double total = 0;
        for (int x : data) {
            total += x;
        }
        this.rata2 = total / data.length;

        return this;
    }

    public double getRata2() {
        return rata2;
    }
}
