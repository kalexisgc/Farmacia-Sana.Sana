/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
public class Autenticación {
    private ArrayList<Usuario> Usuarios = new ArrayList<>();
    private Usuario Sesion_activa = null;
    public Autenticación (){
        Usuarios.add(new Usuario ("Admin","Admin",Usuario.Rol.Administrador));
        Usuarios.add(new Usuario ("Cajero","Cajero",Usuario.Rol.Cajero));
        Usuarios.add(new Usuario ("Almacenero","Almacenero",Usuario.Rol.Almacenero));
    }
    public boolean Iniciar_sesión (String Nombre_usuario, String Constraseña){
        for (Usuario U:Usuarios){
            if(U.Autentificar(Nombre_usuario, Constraseña)){
                Sesion_activa = U;
                System.out.println("\n Bienvenido " + U.getNombre_usuario()+ U.getRol());
                return true;
            }
        }
        System.out.println("\n No autorizado");
        return false;
    }
    public void Cerrar_sesión(){
        if (Sesion_activa != null){
            System.out.println("Sesión  "+ Sesion_activa.getNombre_usuario() + "cerrada");
        }
        Sesion_activa=null;
    }
    public boolean Sesión_abierta(){return Sesion_activa != null;}
    public Usuario getSesión_abierta(){return Sesion_activa;}
    public boolean Permiso_concedido(Usuario.Rol...Roles_permitidos){
        if (Sesion_activa == null){
            System.out.println(" Sin sesión activa.");
            return false;
        }
        for (Usuario.Rol R:Roles_permitidos){
            if (Sesion_activa.getRol() == R)return true;
        }
        System.out.println("Acceso denegado, " + Sesion_activa.getRol()+ "no tiene permiso.");
        return false;
    }
    public boolean Registrar_usuario(String Nombre_usuario,String Contraseña,Usuario.Rol R){
        if(!Permiso_concedido(Usuario.Rol.Administrador))return false;
        for (Usuario U:Usuarios){
            if(U.getNombre_usuario().equalsIgnoreCase(Nombre_usuario)){
                System.out.println("El usuario " + Nombre_usuario + "ya existe");
                return false;
            }
        }
        Usuarios.add(new Usuario(Nombre_usuario,Contraseña,R));
        System.out.println("Usuario " + Nombre_usuario + " registrado con el rol");
        return true;
    }
    public void Listar_usuarios (){
        if(!Permiso_concedido(Usuario.Rol.Administrador)) return;
        System.out.println("\n Usuarios registrados");
        for (Usuario U: Usuarios){
           System.out.println("  • " + U);
        }
    }
}