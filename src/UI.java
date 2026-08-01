import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class UI {

    public static void Menu(Connection con) throws SQLException {
        Scanner teclado = new Scanner (System.in);
        int opc = 0;
        System.out.println("---- Menu de Opciones ----");
                System.out.println("[1] Ingresar Vehiculo");
        System.out.println("[2] Ver los Vehiculos Registrados");
        System.out.println("[3] Modificar Vehiculo por Placa");
                System.out.println("[4] Eliminar Vehiculo por Placa");
                System.out.println("[5] Ver cuantos Camiones, Autos, y Motos hay");
                System.out.println("[6] Salir");
        opc = teclado.nextInt();
        switch (opc){
            case 1:

                System.out.println("Ingresar el tipo de Vehiculo");
                System.out.println("[1] Moto");
                System.out.println("[2] Auto");
                System.out.println("[3] Camion");
                int tipoS = teclado.nextInt();
                teclado.nextLine();
                System.out.println("Ingresar placas");
                String placas = teclado.nextLine();
                System.out.println("ingresar color");
                String color = teclado.nextLine();
                System.out.println("Ingresar Horas");
                int horas = teclado.nextInt();
                teclado.nextLine();
                try{
                    switch(tipoS){
                        case 1:
                            Moto moto = new Moto(placas, color, horas);
                            moto.add(con);
                            break;
                        case 2:
                            Auto auto = new Auto(placas, color, horas);
                            auto.add(con);
                            break;
                        case 3:
                            Camion camion = new Camion(placas, color, horas);
                            camion.add(con);
                            break;
                        default:
                            System.out.println("Opcion no valida");
                            break;
                    }
                }catch (Exception e){
                    System.out.println("argumento no valido, "+e.getMessage());
                }

                break;
            case 2:
                Moto.MostrarMotos(con);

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
