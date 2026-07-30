import java.sql.Connection;
import java.util.Scanner;

public class UI {

    public static void Menu(Connection con){
        Scanner teclado = new Scanner (System.in);
        int opc = 0;
        System.out.println("---- Menu de Opciones ----");
                System.out.println("[1] Ingresar Vehiculo");
        System.out.println("[2] Ver los Vehiculos Rgistrados");
        System.out.println("[3] Modificar Vehiculo por Placa");
                System.out.println("[4] Eliminar Vehiculo por Placa");
                System.out.println("[5] Ver cuantos Camiones, Autos, y Motos hay");
                System.out.println("[6] Salir");
        opc = teclado.nextInt();
        switch (opc){
            case 1:
                System.out.println("Ingresar el tipo de Vehiculo");
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                break;
        }
    }
}
