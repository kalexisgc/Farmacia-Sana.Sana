/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
public abstract class Medicamento {
    private String Código;
    private String Nombre;
    protected double Precio;
    protected int Stock;
    protected boolean Disponible =true;

    public Medicamento(String Código, String Nombre, double Precio, int Stock) {
        this.Código = Código;
        this.Nombre = Nombre;
        this.Precio = Precio;
        this.Stock = Stock;
    }
    public final String Mostrar_código(){return Código;}
    public String getNombre(){return Nombre;}
    public int getStock(){return Stock;}
    public double getPrecio(){return Precio;}
    public boolean Disponibilidad(){return Disponible;}
    public void setDisponibilidad(boolean Disponible){this.Disponible=Disponible;}
    public String Mostrar_datos(){
        StringBuilder Sb = new StringBuilder();
        Sb.append("Código ").append(Código).append("\n");
        Sb.append("Nombre ").append(Nombre).append("\n");
        Sb.append("Precio ").append(Precio).append("\n");
        Sb.append("Stock ").append(Stock).append("\n");
        return Sb.toString();
    }
    public abstract double Calcular_IGV();
    public abstract double Calcular_precio_final();
    public abstract String Realizar_venta(int Cantidad);
}