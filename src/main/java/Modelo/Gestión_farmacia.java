/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import Interfaces.Vendible;
import java.util.Iterator;
public class Gestión_farmacia {
    private ArrayList<Medicamento> Medicamentos = new ArrayList();
    private Autenticación Auth;
    public Gestión_farmacia(){
        this.Medicamentos = new ArrayList<>();
        this.Auth=Auth;
    }
    public void Registrar_medicamento(Medicamento Med){
        if(!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero,Usuario.Rol.Almacenero)) return;
        if(Verificación_código_existente(Med.Mostrar_código())){
            System.out.println("El código  " + Med.Mostrar_código() + " ya está registrado"); return;
        }
        Medicamentos.add(Med);
        System.out.println("Medicamento registrado " + Med.getNombre());
    }
    
    public void Listar_inventario(){
        if(!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero,Usuario.Rol.Almacenero)) return;
        System.out.println(" Inventario de Sana sana ");
        for(Medicamento Med : Medicamentos){
            System.out.println(Med.Mostrar_datos());
            System.out.println(" Precio final unitario en S/. " + Med.Calcular_precio_final());
            System.out.println("-----------------------------------");
        }
    }
    
    public Medicamento Buscar_by_código(String Código){
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero,Usuario.Rol.Almacenero)) return null;
        for(Medicamento Med : Medicamentos){
            if(Med.Mostrar_código().equalsIgnoreCase(Código)){return Med;}
        }
        return null;
    }
    
    public boolean Verificación_código_existente(String Código){
        for (Medicamento Med : Medicamentos){
            if (Med.Mostrar_código().equalsIgnoreCase(Código)) {return true;}
        }
        return false;
    }
    
    public double IGV_total (){
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero)) return -1;
        double Total = 0;
        for(Medicamento Med : Medicamentos){
            Total += Med.Calcular_IGV();
        }
        return Total;
    }
    
    public void Contar_by_tipo(){
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero))return;
        int Comerciales =0, Genéricos =0;
        for (Medicamento Med : Medicamentos)
            if(Med instanceof Medicamento_comercial){Comerciales++;}
            else if (Med instanceof Medicamento_genérico) {Genéricos++;}
        System.out.println("\n Conteo por tipo de medicamento ");
        System.out.println(" Comerciales " + Comerciales);
        System.out.println(" Genéricos " + Genéricos);
        System.out.println(" Total en almacén " + Medicamentos.size());
    }
    public String Mostrar_meds_with_oferta(){
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero))return "";
        if (Medicamentos.isEmpty()){
            return " Lista vacía";
        }
        StringBuilder Sb = new StringBuilder();
        Sb.append("   Medicamentos en oferta  ");
        boolean Ofertas_activas = false;
        for (Medicamento Med :Medicamentos ){
            if (Med instanceof Vendible && ((Vendible) Med).En_oferta()) {
                Ofertas_activas = true;
                Sb.append(Med.Mostrar_datos());
                Sb.append(" Precio final c/descuento: S/. ")
                  .append(String.format("%.2f", Med.Calcular_precio_final())).append("\n");
                Sb.append("───────────────────────────────────────────\n");
            }
        }
        if(Ofertas_activas)Sb.append("no hay medicamentos en oferta actualmmente");
        return Sb.toString();
    }
    
    public String Alerta_stock (){
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Almacenero))return "";
        if (Medicamentos.isEmpty()){return " El inventario está vacío";}
        StringBuilder Sb =new StringBuilder ();
        Sb.append(" Alerta de reabastecimiento \n");
        double Inversión_estimada_total=0;
        boolean Ofertas_activas=false;
        for (Medicamento Med: Medicamentos){
                if(Med.getStock()<10){
                    Sb.append(" Medicamento ").append(Med.getNombre()).append("\n");
                    Sb.append(" Código ").append(Med.Mostrar_código()).append(" Stock actual ").append(Med.getStock()).append(" unidades \n");
                    double Costo_reposición =Med.Precio * 50;
                    Inversión_estimada_total += Costo_reposición;
                    Sb.append("Inversión de reposición de 50 unidades es S/. ").append(Costo_reposición).append("\n");
                    Sb.append(String.format("%.2f",Costo_reposición)).append("\n");
                    Sb.append("----------------------------------------------------\n");
                }
        }
        if (Ofertas_activas) Sb.append(" Todos los medicamentos tienen stock suficiente.\n");
        Sb.append(" Inversión total requerida: S/. ")
          .append(String.format("%.2f", Inversión_estimada_total)).append("\n");
        return Sb.toString();
    
    }
    public void Realizar_venta(String Código,int Cantidad){
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Cajero))return;
        Medicamento Med =null;
        for(Medicamento M: Medicamentos){ 
            if (Med.Mostrar_código().equalsIgnoreCase(Código)){Med = M;break;}
        }
        if (Med == null) { System.out.println(" Medicamento no encontrado "); return; }
        if (!Med.Disponibilidad()) {
            System.out.println(" El medicamento no está disponible en catálogo "); return;
        }
        System.out.println(Med.Realizar_venta(Cantidad));
    }
    
    public boolean Sincronizar_disponibilidad(String Código) {
        if (!Auth.Permiso_concedido(Usuario.Rol.Administrador,Usuario.Rol.Almacenero)) return false;
    Iterator<Medicamento> It = Medicamentos.iterator(); 
    
    while (It.hasNext()) {
        Medicamento Med = It.next();
        
        if (Med.Mostrar_código().equalsIgnoreCase(Código)) {
            
            if (Med.getStock() <= 10 && Med.Disponibilidad()) {
                Med.setDisponibilidad(false);
                System.out.println("El producto " + Med.getNombre() 
                    + " está en oculto por stock crítico (" 
                    + Med.getStock() + " unidades)");
                return true;
            
            } else if (Med.getStock() > 10 && !Med.Disponibilidad()) {
                Med.setDisponibilidad(true);
                System.out.println("El producto " + Med.getNombre() 
                    + " vuelve al catálogo (" 
                    + Med.getStock() + " unidades)");
                return true;
            
            } else {
                System.out.println("El producto " + Med.getNombre() 
                    + " se encuentra disponible en el catálogo");
                return false;
            }
        }
    }
    
    System.out.println("Producto no registrado con ese código " + Código);
    return false;
}
}
    
    