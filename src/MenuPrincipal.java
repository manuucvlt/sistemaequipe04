import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {

        setTitle("Menu Principal - Admin");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar menu = new JMenuBar();
        JMenu menuCadastro = new JMenu("Cadastros");

        JMenuItem itemCliente = new JMenuItem("Cadastro de Cliente");
        JMenuItem itemProduto = new JMenuItem("Cadastro de Produto");
        JMenuItem itemSair = new JMenuItem("Sair");

        menuCadastro.add(itemCliente);
        menuCadastro.add(itemProduto);
        menuCadastro.addSeparator();
        menuCadastro.add(itemSair);

        menu.add(menuCadastro);
        setJMenuBar(menu);

        // Ações
        itemCliente.addActionListener(e -> new JanelaCadastroCliente());
        itemProduto.addActionListener(e -> new CadastroProduto());
        itemSair.addActionListener(e -> System.exit(0));

        JLabel texto = new JLabel("Bem-vindo, Admin!", SwingConstants.CENTER);
        texto.setFont(new Font("Arial", Font.BOLD, 22));
        add(texto, BorderLayout.CENTER);

        setVisible(true);
    }
}
