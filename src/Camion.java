import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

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
}
