package principal;

import dao.ConexaoDB;
import java.awt.*;
import javax.swing.*;
import telas.*;

public class MedConnect extends JFrame {
    
    private JTextField txtEmail;
    private JPasswordField txtSenha;
    
    // Cores do sistema (conforme documentação)
    private final Color COR_FUNDO = new Color(223, 240, 246);      // #DFF0F6
    private final Color COR_AZUL_PRINCIPAL = new Color(19, 123, 208); // #137BD0
    private final Color COR_AZUL_MENU = new Color(30, 64, 175);    // #1E40AF
    private final Color COR_LINK = new Color(19, 123, 208);        // #137BD0
    
    public MedConnect() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("MedConnect - Sistema de Gestão Médica");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(null);
        
        // Testar conexão com banco ao iniciar
        testarConexaoBanco();
        
        // Título
        JLabel lblTitulo = new JLabel("MedConnect");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 96));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(200, 80, 880, 100);
        add(lblTitulo);
        
        // Campo Email
        JLabel lblEmail = new JLabel("Email ou CPF/CRM");
        lblEmail.setFont(new Font("Roboto", Font.BOLD, 32));
        lblEmail.setBounds(200, 220, 400, 40);
        add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Roboto", Font.PLAIN, 24));
        txtEmail.setBounds(200, 270, 880, 60);
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(209, 221, 239), 2),
            BorderFactory.createEmptyBorder(0, 10, 0, 10)
        ));
        add(txtEmail);
        
        // Campo Senha
        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setFont(new Font("Roboto", Font.BOLD, 32));
        lblSenha.setBounds(200, 350, 400, 40);
        add(lblSenha);
        
        txtSenha = new JPasswordField();
        txtSenha.setFont(new Font("Roboto", Font.PLAIN, 24));
        txtSenha.setBounds(200, 400, 880, 60);
        txtSenha.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(209, 221, 239), 2),
            BorderFactory.createEmptyBorder(0, 10, 0, 10)
        ));
        add(txtSenha);
        
        // Botão Login
        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Roboto", Font.BOLD, 48));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(COR_AZUL_PRINCIPAL);
        btnLogin.setFocusPainted(false);
        btnLogin.setBounds(200, 500, 880, 80);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(e -> realizarLogin());
        add(btnLogin);
        
        // Link Esqueceu senha
        JLabel lblEsqueceuSenha = new JLabel("<html><u>Esqueceu a senha? clique aqui</u></html>");
        lblEsqueceuSenha.setFont(new Font("Roboto", Font.PLAIN, 24));
        lblEsqueceuSenha.setForeground(COR_LINK);
        lblEsqueceuSenha.setHorizontalAlignment(SwingConstants.CENTER);
        lblEsqueceuSenha.setBounds(200, 600, 880, 40);
        lblEsqueceuSenha.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(lblEsqueceuSenha);
    }
    
    private void testarConexaoBanco() {
        ConexaoDB db = new ConexaoDB();
        if (!db.testarConexao()) {
            JOptionPane.showMessageDialog(this, 
                "⚠️ Não foi possível conectar ao banco de dados!\n\n" +
                "Verifique:\n" +
                "1. MySQL está rodando\n" +
                "2. Banco 'medconnect' existe\n" +
                "3. Senha está correta no ConexaoDB.java\n\n" +
                "O sistema pode não funcionar corretamente.",
                "Aviso de Conexão",
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void realizarLogin() {
        String email = txtEmail.getText();
        String senha = new String(txtSenha.getPassword());
        
        // Validações
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Email/CPF/CRM é obrigatório!", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        if (senha.length() < 6) {
            JOptionPane.showMessageDialog(this, 
                "Senha deve ter no mínimo 6 caracteres!", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            txtSenha.requestFocus();
            return;
        }
        
        // Validação de formato de email (básica)
        if (email.contains("@") && !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, 
                "Formato de email inválido!", 
                "Erro de Validação", 
                JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        // Login bem-sucedido - abrir Dashboard
        JOptionPane.showMessageDialog(this, 
            "Login realizado com sucesso!\nBem-vindo ao MedConnect!", 
            "Sucesso", 
            JOptionPane.INFORMATION_MESSAGE);
        
        Dashboard dashboard = new Dashboard();
        dashboard.setVisible(true);
        this.dispose();
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new MedConnect().setVisible(true));
    }
}