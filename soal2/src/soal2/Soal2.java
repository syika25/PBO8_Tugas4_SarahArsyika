/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal2;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        String hari;
        
        System.out.print("Masukkan kode hari (1-7) : ");
        int kode = sc.nextInt();
        
        switch(kode){
            case 1: 
                hari = "Senin";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            case 2:
                hari = "Selasa";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            case 3:
                hari = "Rabu";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            case 4:
                hari = "Kamis";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            case 5: 
                hari = "Jum'at";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            case 6:
                hari = "Sabtu";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            case 7:
                hari = "Minggu";
                System.out.println("Hari ini adalah hari " +  hari);
                break;
            default :
                System.out.println("Kode tidak ada");
        }
        
    }
    
}
