/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal3;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan NIK                 : ");
        String nik = sc.nextLine();
        System.out.print("Masukkan nama                : ");
        String nama = sc.nextLine();
        System.out.print("Masukkan Status Pernikahan   : ");
        String status = sc.nextLine();
        
        System.out.println("---Kode pilihan---");
        System.out.println("1. Menikah");
        System.out.println("2. Belum nikah");
        System.out.println("3. Cerai");
        System.out.println("4. Menikah dan punya anak");
        System.out.print("Masukkan kode                : ");
        int gol = sc.nextInt();
        
        System.out.print("Masukkan jumlah anak         : ");
        int jA = sc.nextInt();
        
        double gP = 0;
        
        switch(gol){
            case 1:
                status = "Menikah";
                gP = 1200000;
                break;
            case 2:
                status = "Belum menikah";
                gP = 1500000;
                break;
            case 3:
                status = "Cerai";
                gP = 1750000;
                break;
            case 4:
                status = "Menikah dan punya anak";
                gP = 2000000;
                break;
            default :
                System.out.println("Kode golongan tidak ada.");
        }
        
        double tP = 0.10 * gP;
        double tA = 0.05 * gP * jA;
        double gB = gP + tP + tA;
        
        System.out.println("\n===Data Gaji Karyawan===");
        System.out.println("NIK                 : " + nik);
        System.out.println("Nama                : " + nama);
        System.out.println("Kode golongan       : " + gol);
        System.out.println("Status pernikahan   : " + status);
        System.out.println("Jumlah anak         : " + jA);
        System.out.println("Gaji pokok          : " + gP);
        System.out.println("Tunjangan pasangan  : " + tP);
        System.out.println("Tunjangan anak      : " + tA);
        System.out.println("Gaji bersih         : " + gB);
    }
    
}
