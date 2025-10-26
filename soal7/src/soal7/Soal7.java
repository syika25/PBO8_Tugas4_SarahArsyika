/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal7;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===PROGRAM PERHITUNGAN LUAS BANGUN DATAR===");
        System.out.println("1. Luas Persegi");
        System.out.println("2. Luas Segitiga");
        System.out.println("3. Luas Lingkaran");
        System.out.println("4. Luas Trapesium");
        System.out.println("5. Luas Layang-layang");
        
        System.out.print("Pilihh menu (1-5) : ");
        int pilih = sc.nextInt();
        
        double luas = 0;
        
        switch(pilih){
            case 1:
                System.out.print("Masukkan sisi : ");
                double s = sc.nextDouble();
                luas = s * s;
                break;
            case 2:
                System.out.print("Masukkan alas : ");
                double a = sc.nextDouble();
                System.out.print("Masukkan tinggi : ");
                double t = sc.nextDouble();
                luas = 0.5 * a * t;
                break;
            case 3:
                System.out.print("Masukkan jari-jari : ");
                double r = sc.nextDouble();
                luas = 3.14 * r * r;
                break;
            case 4:
                System.out.print("Masukkan sisi sejajar 1 : ");
                double s1 = sc.nextDouble();
                System.out.print("Masukkan sisi sejajar 2 : ");
                double s2 = sc.nextDouble();
                System.out.print("Masukkan tinggi : ");
                double ti = sc.nextDouble();
                luas = 0.5 * (s1 + s2) * ti;
                break;
            case 5:
                System.out.print("Masukkan diagonal 1 : ");
                double d1 = sc.nextDouble();
                System.out.print("Masukkan diagonal 2 : ");
                double d2 = sc.nextDouble();
                luas = 0.5 * d1 * d2;
                break;
            default :
                System.out.println("Pilihan tidak ada.");
        }
        
        System.out.println("Luas bangun datar : " + luas);
    }
    
}
