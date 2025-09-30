/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antarmuka;

/**
 *
 * @author HP
 */
public class Main {
    public static void main (String args[]){
        System.out.println("########################################################");
        SegiEmpat se = new SegiEmpat();
        se.panjang = 10;
        se.lebar = 10;
        se.hitungLuas();
        se.hitungKeliling();
        System.out.println("Luas Segi empat sebelum di perbesar : " +se.luas);
        System.out.println("Keliling Segi empat sebelum di perbesar : " +se.keliling);
        System.out.println("--------------------------------------------------------");
        se.perbesar();
        se.hitungLuas();
        se.hitungKeliling();
        System.out.println("--------------------------------------------------------");
        System.out.println("Luas Segi empat setelah di perbesar : " +se.luas);
        System.out.println("Keliling Segi empat setelah di perbesar : " +se.keliling);
        System.out.println("--------------------------------------------------------");
        se.perkecil();
        se.hitungLuas();
        se.hitungKeliling();
        System.out.println("Luas Segi empat setelah di perkecil : " +se.luas);
        System.out.println("Keliling Segi empat setelah di perkecil : " +se.keliling);
        System.out.println("========================================================");
        Lingkaran o = new Lingkaran();
        o.JariJari =  14;
        o.hitungLuas();
        o.hitungKeliling();
        System.out.println("Luas Lingkaran sebelum di perbesar : " +o.luas);
        System.out.println("Keliling Lingkaran sebelum di perbesar : " +o.keliling);
        o.perbesar();
        o.hitungLuas();
        o.hitungKeliling();
        System.out.println("--------------------------------------------------------");
        System.out.println("Luas Lingkaran setelah di perbesar : " +o.luas);
        System.out.println("Keliling Lingkaran setelah di perbesar : " +o.keliling);
        System.out.println("--------------------------------------------------------");
        o.perkecil();
        o.hitungLuas();
        o.hitungKeliling();
        System.out.println("Luas Lingkaran setelah di perkecil : " +o.luas);
        System.out.println("Keliling Lingkaran setelah di perkecil : " +o.keliling);
        System.out.println("========================================================");
        SegitigaSamaKaki stsk = new SegitigaSamaKaki();
        stsk.alas = 10;
        stsk.tinggi = 4;
        stsk.hitungLuas();
        stsk.hitungKeliling();
        System.out.println("Luas Segitiga sama kaki  sebelum di perbesar : " +stsk.luas);
        System.out.println("Keliling Segitiga sama kaki sebelum di perbesar : " +stsk.keliling);
        stsk.perbesar();
        stsk.hitungLuas();
        stsk.hitungKeliling();
        System.out.println("--------------------------------------------------------");
        System.out.println("Luas Segitiga sama Kaki setelah di perbesar : " +stsk.luas);
        System.out.println("Keliling Segitiga sama kaki setelah di perbesar : " +stsk.keliling);
        System.out.println("--------------------------------------------------------");
        stsk.perkecil();
        stsk.hitungLuas();
        stsk.hitungKeliling();
        System.out.println("Luas Segitiga sama Kaki setelah di perkecil : " +stsk.luas);
        System.out.println("Keliling Segitiga sama kaki setelah di perkecil : " +stsk.keliling);
        System.out.println("########################################################");
    }
}