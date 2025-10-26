/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal6;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Apakah memiliki kartu member (y/n) ? ");
        char member = sc.next().charAt(0);
        
        System.out.print("Masukkan total belanjaan : ");
        double belanja = sc.nextDouble();
        
        double diskon = 0;
        
        if(member == 'y' || member == 'Y'){
            if(belanja > 500000) diskon = 50000;
            else if(belanja > 100000) diskon = 15000;
        }else{
            if(belanja > 100000) diskon = 10000;
        }
        
        double tB = belanja - diskon;
        
        System.out.print("Masukkan uang pembayaran : ");
        double bayar = sc.nextDouble();
        
        double  kembalian = bayar - tB;
        
        System.out.println("\n===Stru Belanja===");
        System.out.println("Total belanja    : " + belanja);
        System.out.println("Diskon           : " + diskon);
        System.out.println("Total Bayar      : " + tB);
        System.out.println("Uang pembayaran  : " + bayar);
        System.out.println("Kembalian        : " + kembalian);
    }
    
}
