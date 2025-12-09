import java.sql.Connection;
import java.sql.PreparedStatement;

public class ClienteDAO {

    private Connection conn;

    public ClienteDAO(){
        conn = Conexao.getConnection();
    }

    public void salvar(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, email, senha, endereco, telefone, dataNascimento) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getSenha());
            stmt.setString(4, cliente.getEndereco());
            stmt.setString(5, cliente.getTelefone());
            stmt.setString(6, cliente.getDataNascimento());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
