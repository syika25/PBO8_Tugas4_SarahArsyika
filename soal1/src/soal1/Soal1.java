/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal1;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class Soal1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan : ");
        int bil = sc.nextInt();
        
        if(bil % 2 == 0){
            System.out.println(bil + " adalah bilangan genap.");
        }else{
            System.out.println(bil + " adalah bilangan ganjil.");
        }
    }
    
}
