import java.sql.Connection;
import java.sql.PreparedStatement;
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
}
