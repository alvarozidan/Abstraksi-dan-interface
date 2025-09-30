/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antarmuka;

/**
 *
 * @author HP
 */
public abstract class Lingkaran extends BangunDatar implements Resizeable {
     public int JariJari;
    
    @Override
    public void hitungLuas(){
        this.luas = Math.PI*JariJari*JariJari;
    }
    
    @Override
    public void hitungKeliling(){
        this.keliling = 2*Math.PI*JariJari;
    }
    
//    @Override
//    public void perbesar(){
//        this.JariJari = 2*this.JariJari;
//    }
    
    @Override
    public void perkecil(){
        this.JariJari =(int) 0.5*(this.JariJari);
    }
}
