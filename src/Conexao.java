import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/cadastro?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = ""; // coloque a sua senha do MySQL aqui

            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            throw new RuntimeException("Erro na conexão: " + e.getMessage());
        }
    }
}
