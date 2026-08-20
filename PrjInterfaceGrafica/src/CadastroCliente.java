import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroCliente extends JFrame {

    private JLabel lblNome;
    private JLabel lblCpf;
    private JLabel lblEmail;
    private JLabel lblTelefone;

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtEmail;
    private JTextField txtTelefone;

    private JButton btnSalvar;
    private JButton btnLimpar;

    public CadastroCliente() {

        setTitle("Cadastro de Cliente");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sem Layout
        setLayout(null);

        // Labels
        lblNome = new JLabel("Nome:");
        lblCpf = new JLabel("CPF:");
        lblEmail = new JLabel("E-mail:");
        lblTelefone = new JLabel("Telefone:");

        // campo
        txtNome = new JTextField();
        txtCpf = new JTextField();
        txtEmail = new JTextField();
        txtTelefone = new JTextField();

        // criar botoes
        btnSalvar = new JButton("Salvar");
        btnLimpar = new JButton("Limpar");

        // posicionando as labels
        lblNome.setBounds(30, 30, 80, 25);
        lblCpf.setBounds(30, 70, 80, 25);
        lblEmail.setBounds(30, 110, 80, 25);
        lblTelefone.setBounds(30, 150, 80, 25);

        // posicionando campos
        txtNome.setBounds(100, 30, 230, 25);
        txtCpf.setBounds(100, 70, 230, 25);
        txtEmail.setBounds(100, 110, 230, 25);
        txtTelefone.setBounds(100, 150, 230, 25);

        // posicionando os botoes
        btnSalvar.setBounds(100, 200, 100, 30);
        btnLimpar.setBounds(210, 200, 100, 30);

        add(lblNome);
        add(lblCpf);
        add(lblEmail);
        add(lblTelefone);

        add(txtNome);
        add(txtCpf);
        add(txtEmail);
        add(txtTelefone);

        add(btnSalvar);
        add(btnLimpar);
        
      //acao do botao salvar
        btnSalvar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String nome = txtNome.getText();
                String cpf = txtCpf.getText();
                String email = txtEmail.getText();
                String telefone = txtTelefone.getText();

                String dados = "DADOS DO CLIENTE\n\n"
                        + "Nome: " + nome
                        + "\nCPF: " + cpf
                        + "\nE-mail: " + email
                        + "\nTelefone: " + telefone;

                JOptionPane.showMessageDialog(
                        null,
                        dados,
                        "Cadastro do Cliente",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        //acao do botao limpar
        btnLimpar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                txtNome.setText("");
                txtCpf.setText("");
                txtEmail.setText("");
                txtTelefone.setText("");
            }
        });

        setVisible(true);
    }
}