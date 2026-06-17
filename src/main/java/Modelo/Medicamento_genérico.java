/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
public class Medicamento_genérico extends Medicamento {
    private String Concentración;
    public Medicamento_genérico(String Código, String Nombre, double Precio, int Stock, String Concentración){
        super(Código, Nombre, Precio, Stock);
        this.Concentración=Concentración;
    }
    @Override
    public double Calcular_IGV(){return Precio * 0.18;}
    @Override
    public double Calcular_precio_final(){return Precio + Calcular_IGV();}
    @Override
    public String Realizar_venta(int Cantidad){
        if (Cantidad > Stock){return " Stock insuficiente para " + getNombre();}
        Stock -= Cantidad;return " Venta de génerica realizada con el total S/. " + (Calcular_precio_final()*Cantidad);
    } 
    @Override 
    public String Mostrar_datos(){
        StringBuilder Sb = new StringBuilder(super.Mostrar_datos());
        Sb.append("Tipo : genérico \n");
        Sb.append (" Concentración  ").append(Concentración).append("\n");
        return Sb.toString();
    }
}