import javax.swing.*;
import java.awt.*;

public class JanelaCadastroCliente extends JFrame {

    private JTextField campoNome, campoEmail, campoEndereco, campoTelefone, campoData;
    private JPasswordField campoSenha;
    private JButton btnSalvar, btnLimpar, btnCancelar;

    public JanelaCadastroCliente(){

        setTitle("Cadastro de Clientes");
        setSize(500, 430);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelTitulo = new JPanel(new GridLayout(2,1));
        JLabel titulo1 = new JLabel("Cadastro de Cliente", SwingConstants.CENTER);
        titulo1.setFont(new Font("Arial", Font.BOLD, 20));

        painelTitulo.add(titulo1);

        JPanel painel = new JPanel(new GridLayout(8,2,10,10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));

        painel.add(new JLabel("Nome completo:"));
        campoNome = new JTextField();
        painel.add(campoNome);

        painel.add(new JLabel("Email:"));
        campoEmail = new JTextField();
        painel.add(campoEmail);

        painel.add(new JLabel("Senha:"));
        campoSenha = new JPasswordField();
        painel.add(campoSenha);

        painel.add(new JLabel("Endereço:"));
        campoEndereco = new JTextField();
        painel.add(campoEndereco);

        painel.add(new JLabel("Telefone:"));
        campoTelefone = new JTextField();
        painel.add(campoTelefone);

        painel.add(new JLabel("Data de Nascimento:"));
        campoData = new JTextField();
        painel.add(campoData);

        JPanel painelBotoes = new JPanel();
        btnCancelar = new JButton("Cancelar");
        btnSalvar = new JButton("Salvar");
        btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnCancelar);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);

        btnCancelar.addActionListener(e -> dispose());

        btnLimpar.addActionListener(e -> {
            campoNome.setText("");
            campoEmail.setText("");
            campoSenha.setText("");
            campoEndereco.setText("");
            campoTelefone.setText("");
            campoData.setText("");
        });

        btnSalvar.addActionListener(e -> salvarCliente());

        add(painelTitulo, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void salvarCliente(){

        Cliente cliente = new Cliente();

        cliente.setNome(campoNome.getText());
        cliente.setEmail(campoEmail.getText());
        cliente.setSenha(new String(campoSenha.getPassword()));
        cliente.setEndereco(campoEndereco.getText());
        cliente.setTelefone(campoTelefone.getText());
        cliente.setDataNascimento(campoData.getText());

        ClienteDAO dao = new ClienteDAO();
        dao.salvar(cliente);

        JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");
    }
}
