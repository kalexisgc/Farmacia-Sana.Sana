/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package App;
import Modelo.Medicamento;
import Modelo.Medicamento_comercial;
import Modelo.Medicamento_genérico;
import Modelo.Gestión_farmacia;
import Interfaces.Vendible;
import java.util.Scanner;
/**
 *
 * @author Andrea Risco
 */
public class Sana_sana {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        Gestión_farmacia Manager = new Gestión_farmacia();
        int Option;
        do{
            System.out.println("\n Sana sana ");
            System.out.println("1. Registrar medicamento comercial ");
            System.out.println("2. Registra medicamento genérico ");
            System.out.println("3. Mostrar inventario completo ");
            System.out.println("4. Calcular el total de IGV ");
            System.out.println("5. Aolicar oferta por código ");
            System.out.println("6. Reporte de ofertas activas ");
            System.out.println("7. Conteo por tipo de producto");
            System.out.println("8. Alerta de stock ");
            System.out.println("9. Gestión de disponibilidad");
            System.out.println("Seleccionar una opción ");
            Option = Sc.nextInt();
            Sc.nextLine();
            switch (Option){
                case 1:
                    System.out.println("Ingresar código del medicamento comercial");
                    String Código_c = Sc.nextLine();
                    if(Manager.Verificación_código_existente(Código_c)){System.out.println ("El código " + Código_c + " ya está registrado"); break;}
                    System.out.println(" Nombre  ");
                    String Nombre_c = Sc.nextLine();
                    System.out.println(" Precio  ");
                    String Precio_c = Sc.nextLine();
                    System.out.println(" Stock  ");
                    int Stock_c=Sc.nextInt();
                    Sc.nextLine();
                    System.out.println(" Laboratorio  ");
                    String Lab_c = Sc.nextLine();
                    Medicamento Comercial = new Medicamento_comercial(Código_c, Nombre_c, Double.parseDouble(Precio_c), Stock_c, Lab_c);
                    Manager.Registrar_medicamento(Comercial);
                     break;
                case 2:
                    System.out.println("Ingresar código del medicamento genérico ");
                    String Código_g = Sc.nextLine();
                    if(Manager.Verificación_código_existente(Código_g)){System.out.println ("El código " + Código_g + " ya está registrado"); break;}
                    System.out.println(" Nombre  ");
                    String Nombre_g = Sc.nextLine();
                    System.out.println(" Precio  ");
                    String Precio_g = Sc.nextLine();
                    System.out.println(" Stock  ");
                    int Stock_g=Sc.nextInt();
                    Sc.nextLine();
                    System.out.println("Concentración ");
                    String Conc_g = Sc.nextLine();
                    Medicamento Genérico =  new Medicamento_genérico(Código_g, Nombre_g, Double.parseDouble(Precio_g), Stock_g, Conc_g);
                    Manager.Registrar_medicamento(Genérico);
                    break;
                case 3: 
                    Manager.Listar_inventario();
                    break;
                case 4:
                    System.out.println("Total de IGV de almacén en S/. " + Manager.IGV_total());
                    break;
                case 5:
                    System.out.print("Ingrese el código para aplicar oferta  ");
                    String Buscar_código = Sc.nextLine();
                    Medicamento Med_encontrado = Manager.Buscar_by_código(Buscar_código);
                    if (Med_encontrado instanceof Vendible){
                        System.out.println (((Vendible)Med_encontrado).Aplicar_oferta());
                    }
                    else{System.out.println("Medicamento no encontrado o no admite ofertas.");}
                    break;
                case 6:
                    System.out.println(Manager.Mostrar_meds_with_oferta());
                    break;
                case 7:
                    Manager.Contar_by_tipo();
                    break;
                case 8:
                    System.out.println(Manager.Alerta_stock());
                    break;
                case 9:
                    System.out.print("Ingrese el código del medicamento a evaluar ");
                    String Code_eval =Sc.nextLine();
                    boolean Procesado = Manager.Sincronizar_disponibilidad(Code_eval);
                    if (Procesado){
                        System.out.println("  Catálogo actualizado con éxito");
                    }
                    else {System.out.println("  No se realizaron cambios en el catálogo");}
                    break;
                default:
                    System.out.println("Saliendo del programa .......");
                    break;
            }
        }
        while (Option !=0);
    }
}
