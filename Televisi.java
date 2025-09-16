/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasModul3;

/**
 *
 * @author inicl
 */
class Televisi implements AlatElektronik {
    @Override
    public void hidupkan() {
        System.out.println("Televisi dihidupkan");
    }

    @Override
    public void matikan() {
        System.out.println("Televisi dimatikan");
    }
}

class Radio implements AlatElektronik {
    @Override
    public void hidupkan() {
        System.out.println("Radio dihidupkan");
    }

    @Override
    public void matikan() {
        System.out.println("Radio dimatikan");
    }
}
