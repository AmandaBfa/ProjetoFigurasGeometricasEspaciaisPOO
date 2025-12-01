/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author amanda
 */
public class Cone implements IFiguraGeometricaEspacial {
    
    // atributos
    private double raio = 0;
    private double altura = 0;
    
    // metodos
    public Cone() {}
    
    public Cone (double raio, double altura) {
        this.raio = raio;
        this.altura = altura;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    
    public double geratriz() {
        return (Math.sqrt( Math.pow(altura, 2) + Math.pow(raio, 2)));
    }
    
    public double calcularAreaLateral() {
        return (Math.PI * raio * geratriz());
    }
    
    @Override
    public double calcularAreaTotal() {
        return (Math.PI * raio * (geratriz() + raio));
    }

    @Override
    public double calcularVolume() {
        return (1/3 * Math.PI * Math.pow(raio, 2) * altura);
    }

    @Override
    public String obterTipoFIgura() {
        return "Cone";
    }

   
}
