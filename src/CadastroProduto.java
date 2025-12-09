import javax.swing.*;
import java.awt.*;

public class CadastroProduto extends JFrame {

    private JTextField campoNome, campoPreco, campoQuantidade;
    private JTextArea campoDescricao;

    public CadastroProduto() {

        setTitle("Cadastro de Produto");
        setSize(600, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Cadastro de Produto", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        add(titulo, BorderLayout.NORTH);

        JPanel painel = new JPanel(new GridLayout(8, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        painel.add(new JLabel("Nome do Produto:"));
        campoNome = new JTextField();
        painel.add(campoNome);

        painel.add(new JLabel("Preço:"));
        campoPreco = new JTextField();
        painel.add(campoPreco);

        painel.add(new JLabel("Descrição:"));
        campoDescricao = new JTextArea(5, 20);
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        painel.add(new JScrollPane(campoDescricao));

        painel.add(new JLabel("Quantidade:"));
        campoQuantidade = new JTextField();
        painel.add(campoQuantidade);

        add(painel, BorderLayout.CENTER);

        JPanel botoes = new JPanel();

        JButton btnCancelar = new JButton("Cancelar");
        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar");

        botoes.add(btnCancelar);
        botoes.add(btnSalvar);
        botoes.add(btnLimpar);

        add(botoes, BorderLayout.SOUTH);

        btnCancelar.addActionListener(e -> dispose());

        btnLimpar.addActionListener(e -> {
            campoNome.setText("");
            campoPreco.setText("");
            campoDescricao.setText("");
            campoQuantidade.setText("");
        });

        btnSalvar.addActionListener(e -> salvarProduto());

        setVisible(true);
    }

    private void salvarProduto() {

        Produto p = new Produto();

        p.setNome(campoNome.getText());
        p.setPreco(campoPreco.getText());
        p.setDescricao(campoDescricao.getText());
        p.setQuantidade(Integer.parseInt(campoQuantidade.getText()));

        ProdutoDAO dao = new ProdutoDAO();
        dao.salvar(p);

        JOptionPane.showMessageDialog(this, "Produto salvo com sucesso!");
    }
}
