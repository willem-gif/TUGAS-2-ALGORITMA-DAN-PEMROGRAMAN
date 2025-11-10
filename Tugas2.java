package Tugas2;

import java.util.Scanner;

public class Tugas2 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Golongan (A/B/C) : ");
        String golongan = input.nextLine().toUpperCase();
        
        System.out.print("Masukan Jam Lembur : ");
        int jamLembur = input.nextInt();
        
        double gajiPokok;
        double gajiLembur;
        double totalPenghasilan;
        
        if (golongan.equals("A")){
            gajiPokok = 5000000;
        } else if (golongan.equals("B")){
            gajiPokok = 6500000;
        } else if (golongan.equals("C")){
            gajiPokok = 9500000;
        } else {
            System.out.print("Golongan Gaji");
            return;
            
        }
        
        if (jamLembur == 1){
            gajiLembur = gajiPokok * 0.30;
        } else if (jamLembur == 2){
            gajiLembur = gajiPokok * 0.32;
        } else if (jamLembur == 3){
            gajiLembur = gajiPokok * 0.34;
        } else if (jamLembur == 4){
            gajiLembur = gajiPokok * 0.36;
        } else if (jamLembur >= 5){
            gajiLembur = gajiPokok * 0.38;
        } else {
            System.out.print("Jam Lembur");
            return;
            
        }
        totalPenghasilan = gajiPokok + gajiLembur;
        
        System.out.println("Total Penghasilan : Rp "+ totalPenghasilan);
    }
}

        