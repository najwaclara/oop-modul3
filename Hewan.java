/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul3;
import java.util.Scanner;
/**
 *
 * @author inicl
 */
public class Hewan {
    public void suara(){
        System.out.println("Hewan membuat suara");
    }

    void tidur() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

class Anjing extends Hewan{
    @Override
    public void suara(){
        System.out.println("Anjing menggonggong");
    }
}

class Kucing extends Hewan{
    @Override
    public void suara(){
        System.out.println("Kucing mengeong");
    }
}