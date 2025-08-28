/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package example.ads1232_exercicio5;

/**
 *
 * @author camar
 */
public class Ads1232_exercicio5 {

    public static void main(String[] args) {
        Paralelepipedo p1 = new Paralelepipedo(55.5, 30, 25.9);
        
        System.out.println("Volume do Paralelepipedo: " + p1.calcularVolume());
        System.out.println("Area do Paralelepipedo: " + p1.calcularArea());
    }
}
