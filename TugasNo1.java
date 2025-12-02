/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP8;

/**
 *
 * @author Acer
 */
public class TugasNo1 {
    int faktorial;

    public TugasNo1(int faktorial) {
        this.faktorial = faktorial;
        
    }
    
    int hitungFaktorial(){
        return faktorial(faktorial);
    }
    
    int faktorial(int n){
        if (n <= 1) {
            return 1;
        }
        return n*faktorial(n-1);
    }
    
    
    
    
}
