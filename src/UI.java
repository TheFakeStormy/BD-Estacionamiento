import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UI {

    public static void Menu(Connection con) throws SQLException {
        Scanner teclado = new Scanner(System.in);
        int opc = 0;
        boolean menu = true;
        do {


        System.out.println("---- Menu de Opciones ----");
        System.out.println("[1] Ingresar Vehiculo");
        System.out.println("[2] Ver los Vehiculos Registrados");
        System.out.println("[3] Modificar Vehiculo por Placa");
        System.out.println("[4] Eliminar Vehiculo por Placa");
        System.out.println("[5] Ver cuantos Camiones, Autos, y Motos hay");
        System.out.println("[6] Salir");
        opc = teclado.nextInt();
        switch (opc) {
            case 1:
                teclado.nextLine();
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
                try {
                    switch (tipoS) {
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
                } catch (Exception e) {
                    System.out.println("argumento no valido, " + e.getMessage());
                }

                break;
            case 2:
                teclado.nextLine();
                Moto.MostrarMotos(con);
                Auto.MostrarAutos(con);
                Camion.MostrarCamiones(con);
                break;
            case 3:
                teclado.nextLine();
                System.out.println("Ingresar la placa del vehiculo a modificar:");
                String placaMod = teclado.nextLine();
                String sqlSelect = "SELECT tipo FROM [Tabla 1] WHERE placas = ?";
                String tipoVehiculo = null;

                try (PreparedStatement stmtSelect = con.prepareStatement(sqlSelect)) {
                    stmtSelect.setString(1, placaMod);
                    try (ResultSet rs = stmtSelect.executeQuery()) {
                        if (rs.next()) {tipoVehiculo = rs.getString("tipo").trim();
                        }
                    }
                } catch (SQLException e) {
                    System.out.println("Error al buscar el vehículo: " + e.getMessage());
                    break;
                }

                if (tipoVehiculo == null) {
                    System.out.println("No se encontró ningún vehículo registrado con la placa: " + placaMod);
                    break;
                }

                System.out.println("Ingresar el nuevo color:");
                String nuevoColor = teclado.nextLine();
                System.out.println("Ingresar la nueva cantidad de horas:");
                int nuevaHora = teclado.nextInt();
                int nuevaTarifa = 0;

                if (tipoVehiculo.equalsIgnoreCase("Moto")) {
                    Moto m = new Moto(placaMod, nuevoColor, nuevaHora);
                    nuevaTarifa = m.tarifa();
                } else if (tipoVehiculo.equalsIgnoreCase("Auto")) {
                    Auto a = new Auto(nuevoColor, placaMod, nuevaHora);
                    nuevaTarifa = a.tarifa();
                } else if (tipoVehiculo.equalsIgnoreCase("Camion")) {
                    Camion c = new Camion(placaMod, nuevoColor, nuevaHora);
                    nuevaTarifa = c.tarifa();
                } else {
                    System.out.println("Tipo de vehículo no reconocido (" + tipoVehiculo + "), no se actualizó.");
                    break;
                }
                String sqlUpdate = "UPDATE [Tabla 1] SET color = ?, horas = ?, tarifa = ? WHERE placas = ?";

                try (PreparedStatement statement = con.prepareStatement(sqlUpdate)) {
                    statement.setString(1, nuevoColor);
                    statement.setInt(2, nuevaHora);
                    statement.setInt(3, nuevaTarifa);
                    statement.setString(4, placaMod);

                    int filasAfectadas = statement.executeUpdate();
                    if (filasAfectadas > 0) {
                        System.out.println("Vehículo modificado correctamente con nueva tarifa: " + nuevaTarifa);
                    } else {
                        System.out.println("El vehículo no pudo ser modificado.");
                    }
                } catch (SQLException e) {
                    System.out.println("Error al actualizar en la base de datos: " + e.getMessage());
                }
                break;
            case 4:
                teclado.nextLine();
                System.out.println("Ingresar las placas del vehiculo a eliminar");
                String placaElim = teclado.nextLine();
                String sqlDelete = "DELETE FROM [Tabla 1] WHERE placas = ?";
                try (PreparedStatement statement = con.prepareStatement(sqlDelete)) {
                    statement.setString(1, placaElim);

                    int filasAfectadas = statement.executeUpdate();
                    if (filasAfectadas > 0) {
                        System.out.println("Vehiculo eliminado correctamente");
                    } else {
                        System.out.println("El Vehiculo no ha sido eliminadp");
                    }
                } catch (SQLException e) {
                    System.out.println("Error detectado " + e.getMessage());
                }
                break;
            case 5:
                teclado.nextLine();
                Moto.ContarMotos(con);
                Auto.ContarAutos(con);
                Camion.ContarCamiones(con);
                break;
            case 6:
                System.out.println("Saliendo del programa....");
                menu = false;
                break;
            default:
                break;
        }
    } while (menu == true);
    }
}
