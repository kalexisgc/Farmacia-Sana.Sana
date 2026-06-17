/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import Interfaces.Vendible;
public class Medicamento_comercial extends Medicamento implements Vendible{
    private String Laboratorio;
    private boolean Oferta_activa=false;
    public Medicamento_comercial(String Código, String Nombre, double Precio, int Stock, String Laboratorio){
        super(Código, Nombre, Precio, Stock);
        this.Laboratorio=Laboratorio;
    }
    @Override
    public double Calcular_IGV(){return Precio * 0.18;}
    @Override
    public double Calcular_precio_final(){
        double Precio_with_IGV = Precio + Calcular_IGV();
        if(En_oferta()){return Precio_with_IGV * 0.9;}
        return Precio_with_IGV;
    }
    @Override
    public String Realizar_venta(int Cantidad){
        if (Cantidad > Stock){return "Stock insuficiente del medicamento " + getNombre();}
        Stock -= Cantidad; return "Venta exitosa con el total de S/. " + (Calcular_precio_final() * Cantidad);
    }
    @Override
    public String Aplicar_oferta(){
        if (Oferta_activa){return " El medicamento ya tiene una oferta activa";}
        Oferta_activa=true;return "Oferta especial aplicada";
    }
    @Override
    public boolean En_oferta (){return Oferta_activa;}
    @Override 
    public String Mostrar_datos(){
        StringBuilder Sb = new StringBuilder(super.Mostrar_datos());
        Sb.append(" Tipo : comercial \n ");
        Sb.append (" Laboratorio  ").append(Laboratorio).append("\n");
        Sb.append(" Verificar si tiene oferta ").append(Oferta_activa ? "Sí": "No").append("\n");
        return Sb.toString();
    }
}