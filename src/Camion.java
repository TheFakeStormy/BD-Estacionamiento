import java.sql.*;

public class Camion implements Vehiculo{

    private String placas;
    private String color;
    private int horas;

    @Override
    public String tipo() {
        return "Camion";
    }
    @Override
    public int tarifa() {
        return (5 * horas)+3;
    }

    public Camion(String placas, String color, int horas) {
        this.placas = placas;
        this.color = color;
        this.horas = horas;
    }

    public void add(Connection con) throws SQLException {
        String sql = "IF NOT EXIST (SELECT FROM [Tabla 1] WHERE placas=?) "+
                "BEGIN "+
                "INSERT INTO [Tabla 1] (placas, tipo, color, horas, tarifa) "+
                "VALUES (?, ?, ?, ?, ?) "+
                "END ";
        PreparedStatement statement = con.prepareStatement(sql);

        statement.setString(1, this.placas);

        statement.setString(2, this.tipo());
        statement.setString(3, this.placas);
        statement.setString(4, this.color);
        statement.setInt(5, this.horas);
        statement.setInt(6, this.tarifa());

        int queryExecStatus = statement.executeUpdate();
        if (queryExecStatus > 0){
            System.out.println("Vehiculo registrado con exito");
        }else{
            System.out.println("Algo salio mal");
        }
    }

    public static void MostrarCamiones(Connection con) throws SQLException{
        String sql = "SELECT id, placas, tipo, color, horas, tarifa FROM [Tabla 1] WHERE tipo = 'Camion'";
        try (PreparedStatement statement = con.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()){

            while(rs.next()){
                int id = rs.getInt("id");
                String placas = rs.getString("placas");
                String tipo = rs.getString("tipo");
                String color = rs.getString("color");
                int horas = rs.getInt("horas");
                int tarifa = rs.getInt("tarifa");

                System.out.println(id+" | "+placas+" | "+tipo+" | "+color+" | "+horas+" | "+tarifa);
            }
        }catch(SQLException e){
            System.out.println("Algo salio mal "+e.getMessage());

        }
    }

    public static void ContarCamiones (Connection con) throws SQLException{
        String sql = "SELECT "+
                " SUM(CASE WHEN LOWER (tipo) = 'Camion' THEN 1 ELSE 0 END) AS Camiones "+
                "FROM [Tabla 1]";
        try(PreparedStatement statement = con.prepareStatement(sql);
        ResultSet rs = statement.executeQuery()){
            while(rs.next()){
                int TCamiones = rs.getInt("Camiones");
                System.out.println("Hay "+TCamiones+" Camiones");
            }
        }catch(SQLException e){
            System.out.println("Error al ejecutar el codigo "+e.getMessage());
        }

    }
}
