/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal5;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan total penjualan salesman : ");
        double p = sc.nextDouble();
        
        double jasa = 0;
        double komisi = 0;
        
        if(p <= 2000000){
            jasa = 100000;
            komisi = 0.10 * p;
        }else if(p <= 5000000){
            jasa = 200000;
            komisi = 0.15 * p;
        }else{
            jasa = 300000;
            komisi = 0.20 * p;
        }
        
        double total = jasa + komisi;
        
        System.out.println("Total pendapatan penjualan selesman : " + total);
    }
    
}
