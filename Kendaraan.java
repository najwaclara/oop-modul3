/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modul3;
import java.util.Scanner;
/**
 *
 * @author inicl
 */
// Interface Kendaraan
public interface Kendaraan {
    void startEngine();
    void stopEngine();
}

// Kelas Mobil yang mengimplementasikan Kendaraan
class Mobil implements Kendaraan {
    public void startEngine() {
        System.out.println("Mesin mobil dinyalakan.");
    }

    public void stopEngine() {
        System.out.println("Mesin mobil dimatikan.");
    }
}

// Kelas Motor yang mengimplementasikan Kendaraan
class Motor implements Kendaraan {
    public void startEngine() {
        System.out.println("Mesin motor dinyalakan.");
    }

    public void stopEngine() {
        System.out.println("Mesin motor dimatikan.");
    }
}