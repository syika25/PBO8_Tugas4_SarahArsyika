/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal4;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan tahun : ");
        int t = sc.nextInt();
        
        if((t % 4 == 0 && t % 100 != 0) || (t % 400 == 0)){
            System.out.println(t + " adalah tahun kabisat.");
        }else{
            System.out.println(t + " bukan tahun kabisat.");
        }
    }
    
}
