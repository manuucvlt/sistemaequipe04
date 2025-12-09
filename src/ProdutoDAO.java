import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProdutoDAO {

    private Connection conn;

    public ProdutoDAO() {
        conn = Conexao.getConnection();
    }

    public void salvar(Produto p) {
        String sql = "INSERT INTO produto (nome, preco, descricao, quantidade) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getPreco());
            stmt.setString(3, p.getDescricao());
            stmt.setInt(4, p.getQuantidade());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
