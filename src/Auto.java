import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Auto implements Vehiculo{

    private String color;
    private String placas;
    private int horas;

    @Override
    public String tipo() {
        return "Auto";
    }
    @Override
    public int tarifa() {
        return 3 * this.horas;
    }

    public Auto(String color, String placas, int horas) {
        this.color = color;
        this.placas = placas;
        this.horas = horas;
    }

    public void add(Connection con) throws SQLException{
        String sql = "IF NOT EXIST (SELECT 1 FROM [Tabla 1] WHERE placas=?) "+
                     "BEGIN "+
                     "INSERT INTO [Tabla 1] (tipo, placas, color, horas, tarifa) "+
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

        if(queryExecStatus > 0){
            System.out.println("Vehiculo registrado");
        }else{
            System.out.println("Algo salio mal");
        }
    }

    public static void MostrarAutos(Connection con) throws SQLException{
        String sql = "SELECT id, placas, tipo, color, horas, tarifa FROM [Tabla 1] WHERE tipo = 'Auto' ";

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
        }catch (SQLException e){
            System.out.println("Algo salio mal "+e.getMessage());
        }
    }

    public static void ContarAutos(Connection con) throws SQLException{
        String sql = "SELECT "+
                " SUM(CASE WHEN LOWER (tipo) = 'Auto' THEN 1 ELSE 0 END) AS Autos "+
                " FROM [Tabla 1]";
        try(PreparedStatement statement = con.prepareStatement(sql);
        ResultSet rs = statement.executeQuery()){
            while(rs.next()){
                int TAutos = rs.getInt("Autos");
                System.out.println("Hay "+TAutos+" Autos");
            }
        }catch(SQLException e){
            System.out.println("Error al ejecutar el codigo "+e.getMessage());
        }
    }
}
