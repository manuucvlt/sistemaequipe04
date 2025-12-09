import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField campoEmail;
    private JPasswordField campoSenha;
    private JButton btnEntrar;

    public Login() {

        setTitle("Login");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Login", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(titulo, BorderLayout.NORTH);

        JPanel painel = new JPanel(new GridLayout(4, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        painel.add(new JLabel("Email:"));
        campoEmail = new JTextField();
        painel.add(campoEmail);

        painel.add(new JLabel("Senha:"));
        campoSenha = new JPasswordField();
        painel.add(campoSenha);

        btnEntrar = new JButton("Entrar");

        painel.add(new JLabel(""));
        painel.add(btnEntrar);

        add(painel, BorderLayout.CENTER);

        btnEntrar.addActionListener(e -> autenticar());

        setVisible(true);
    }

    private void autenticar() {

        String email = campoEmail.getText();
        String senha = new String(campoSenha.getPassword());

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.autenticar(email, senha)) {

            // Apenas admin tem acesso ao menu
            if (email.equals("admin") && senha.equals("admin")) {
                JOptionPane.showMessageDialog(this, "Bem-vindo, Admin!");

                dispose();
                new MenuPrincipal();
            } else {
                JOptionPane.showMessageDialog(this, "Usuário sem permissão de administrador.");
            }

        } else {
            JOptionPane.showMessageDialog(this, "Email ou senha incorretos!");
        }
    }
}
