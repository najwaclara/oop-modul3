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
public class Hewan2 {
    public void suara(){
        System.out.println("Hewan membuat suara");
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
