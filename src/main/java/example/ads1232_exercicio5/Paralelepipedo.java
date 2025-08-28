/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package example.ads1232_exercicio5;

/**
 *
 * @author camar
 */
public class Paralelepipedo {
    private double altura;
    private double largura;
    private double comprimento;

    public Paralelepipedo(double altura, double largura, double comprimento) {
        this.altura = altura;
        this.largura = largura;
        this.comprimento = comprimento;
    }

    public double calcularVolume() {
        return altura * largura * comprimento;
    }

    public double calcularArea() {
        return 2 * ((altura * largura) + (altura * comprimento) + (largura * comprimento));
    }
}
