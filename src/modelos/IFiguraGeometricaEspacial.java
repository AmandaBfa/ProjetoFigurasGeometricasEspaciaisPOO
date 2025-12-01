/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelos;

/**
 *
 * @author amanda
 */
public interface IFiguraGeometricaEspacial {
    
    // ela so possui metodos (cabecalhos), por isso que nao usa o termo abstract - isso é uma caracteristica do java
    public double calcularAreaTotal();
    public double calcularVolume();
    public String obterTipoFIgura();
    
}
