/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasModul3;

import java.util.Scanner;

/**
 *
 * @author inicl
 */
public class ElektronikBeraksi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Pilih alat elektronik:");
        System.out.println("1. Televisi");
        System.out.println("2. Radio");
        System.out.print("Masukkan pilihan Anda (1 atau 2): ");
        int pilihan = scanner.nextInt();

        AlatElektronik alat; // referensi interface

        if (pilihan == 1) {
            alat = new Televisi();
        } else if (pilihan == 2) {
            alat = new Radio();
        } else {
            System.out.println("Pilihan tidak valid.");
            scanner.close();
            return;
        }

        // Tes hidupkan dan matikan
        alat.hidupkan();
        alat.matikan();

        scanner.close();
    }
}

