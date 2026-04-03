package telas;

import dao.PacienteDAO;
import modelo.Paciente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TelaPacientes extends JFrame {
    
    private final Color COR_FUNDO = new Color(223, 240, 246);
    private final Color COR_AZUL_MENU = new Color(30, 64, 175);
    private final Color COR_AZUL_PRINCIPAL = new Color(19, 123, 208);
    private final Color COR_VERDE = new Color(16, 185, 129);
    private final Color COR_VERMELHO = new Color(208, 47, 19);
    private final Color COR_CINZA = new Color(240, 240, 240);
    
    // ✅ VARIÁVEIS DE INSTÂNCIA
    private JPanel pnlPrincipal;
    private JTextField txtNome, txtCPF, txtTelefone, txtEmail;
    private JFormattedTextField txtDataNascimento;
    private JTextArea txtEndereco;
    private JTable tabelaPacientes;
    private DefaultTableModel modeloTabela;
    private Paciente pacienteEditando = null;
    private PacienteDAO pacienteDAO;
    
    public TelaPacientes() {
        pacienteDAO = new PacienteDAO();
        initComponents();      // ✅ PRIMEIRO inicializa componentes
        carregarTabela();      // ✅ DEPOIS carrega dados
    }
    
    private void initComponents() {
        setTitle("MedConnect - Pacientes");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        // Menu Lateral
        JPanel pnlMenu = criarMenu();
        add(pnlMenu);
        
        // ✅ CONTEÚDO PRINCIPAL - INICIALIZAR VARIÁVEL
        pnlPrincipal = new JPanel();
        pnlPrincipal.setBackground(COR_FUNDO);
        pnlPrincipal.setBounds(240, 0, 1040, 800);
        pnlPrincipal.setLayout(null);
        
        // Botão Editar e Título
        JButton btnEditar = new JButton("Editar");
        btnEditar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setBackground(COR_AZUL_PRINCIPAL);
        btnEditar.setBounds(40, 20, 200, 50);
        btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEditar.addActionListener(e -> editarPaciente());
        pnlPrincipal.add(btnEditar);
        
        JLabel lblTitulo = new JLabel("Pacientes");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 64));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(280, 10, 400, 70);
        pnlPrincipal.add(lblTitulo);
        
        // Formulário
        int labelX = 60, labelY = 110, campoX = 60, campoY = 145;
        
        JLabel lblNome = new JLabel("Nome Completo");
        lblNome.setFont(new Font("Roboto", Font.BOLD, 20));
        lblNome.setBounds(labelX, labelY, 300, 30);
        pnlPrincipal.add(lblNome);
        
        txtNome = new JTextField();
        txtNome.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtNome.setBounds(campoX, campoY, 890, 43);
        txtNome.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtNome);
        
        // CPF
        JLabel lblCPF = new JLabel("CPF");
        lblCPF.setFont(new Font("Roboto", Font.BOLD, 20));
        lblCPF.setBounds(labelX, labelY + 65, 300, 30);
        pnlPrincipal.add(lblCPF);
        
        txtCPF = new JFormattedTextField();
        txtCPF.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtCPF.setBounds(campoX, campoY + 65, 890, 43);
        txtCPF.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtCPF);
        
        // Data Nascimento
        JLabel lblData = new JLabel("Data de nascimento");
        lblData.setFont(new Font("Roboto", Font.BOLD, 20));
        lblData.setBounds(labelX, labelY + 130, 300, 30);
        pnlPrincipal.add(lblData);
        
        txtDataNascimento = new JFormattedTextField();
        txtDataNascimento.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtDataNascimento.setBounds(campoX, campoY + 130, 890, 43);
        txtDataNascimento.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtDataNascimento);
        
        // Telefone
        JLabel lblTelefone = new JLabel("Telefone");
        lblTelefone.setFont(new Font("Roboto", Font.BOLD, 20));
        lblTelefone.setBounds(labelX, labelY + 195, 300, 30);
        pnlPrincipal.add(lblTelefone);
        
        txtTelefone = new JFormattedTextField();
        txtTelefone.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtTelefone.setBounds(campoX, campoY + 195, 890, 43);
        txtTelefone.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtTelefone);
        
        // Email
        JLabel lblEmail = new JLabel("E-mail");
        lblEmail.setFont(new Font("Roboto", Font.BOLD, 20));
        lblEmail.setBounds(labelX, labelY + 260, 300, 30);
        pnlPrincipal.add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtEmail.setBounds(campoX, campoY + 260, 890, 43);
        txtEmail.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtEmail);
        
        // Endereço
        JLabel lblEndereco = new JLabel("Endereço");
        lblEndereco.setFont(new Font("Roboto", Font.BOLD, 20));
        lblEndereco.setBounds(labelX, labelY + 325, 300, 30);
        pnlPrincipal.add(lblEndereco);
        
        txtEndereco = new JTextArea();
        txtEndereco.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtEndereco.setBounds(campoX, campoY + 325, 890, 80);
        txtEndereco.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        txtEndereco.setLineWrap(true);
        JScrollPane scrollEndereco = new JScrollPane(txtEndereco);
        scrollEndereco.setBounds(campoX, campoY + 325, 890, 80);
        pnlPrincipal.add(scrollEndereco);
        
        // Botões de Ação (300x65px cada)
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setFont(new Font("Roboto", Font.BOLD, 24));
        btnExcluir.setForeground(Color.WHITE);
        btnExcluir.setBackground(COR_VERMELHO);
        btnExcluir.setBounds(60, 680, 200, 65);
        btnExcluir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnExcluir.addActionListener(e -> excluirPaciente());
        pnlPrincipal.add(btnExcluir);
        
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setBackground(COR_VERDE);
        btnCadastrar.setBounds(290, 680, 200, 65);
        btnCadastrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCadastrar.addActionListener(e -> cadastrarPaciente());
        pnlPrincipal.add(btnCadastrar);
        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBackground(COR_AZUL_PRINCIPAL);
        btnSalvar.setBounds(520, 680, 200, 65);
        btnSalvar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalvar.addActionListener(e -> salvarPaciente());
        pnlPrincipal.add(btnSalvar);
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnBuscar.setForeground(Color.BLACK);
        btnBuscar.setBackground(COR_CINZA);
        btnBuscar.setBounds(750, 680, 200, 65);
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(e -> buscarPaciente());
        pnlPrincipal.add(btnBuscar);
        
        // ✅ ADICIONAR PAINEL PRINCIPAL À FRAME
        add(pnlPrincipal);
    }
    
    private JPanel criarMenu() {
        JPanel pnlMenu = new JPanel();
        pnlMenu.setBackground(COR_AZUL_MENU);
        pnlMenu.setBounds(0, 0, 240, 800);
        pnlMenu.setLayout(null);
        
        JLabel lblMenuTitulo = new JLabel("MedConnect");
        lblMenuTitulo.setFont(new Font("Roboto", Font.BOLD, 28));
        lblMenuTitulo.setForeground(Color.WHITE);
        lblMenuTitulo.setBounds(20, 20, 200, 40);
        pnlMenu.add(lblMenuTitulo);
        
        String[] menuItens = {"Dashboard", "Pacientes", "Médicos", "Consultas", "Prontuários"};
        int y = 120;
        for (String item : menuItens) {
            JButton btnMenu = new JButton(item);
            btnMenu.setFont(new Font("Roboto", Font.PLAIN, 20));
            btnMenu.setForeground(Color.WHITE);
            btnMenu.setBackground(COR_AZUL_MENU);
            btnMenu.setBorder(null);
            btnMenu.setHorizontalAlignment(SwingConstants.LEFT);
            btnMenu.setBounds(20, y, 200, 40);
            btnMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnMenu.setFocusPainted(false);
            
            final String tela = item;
            btnMenu.addActionListener(e -> abrirTela(tela));
            
            pnlMenu.add(btnMenu);
            y += 60;
        }
        
        return pnlMenu;
    }
    
    private void carregarTabela() {
        List<Paciente> pacientes = pacienteDAO.listarTodos();
        
        String[] colunas = {"ID", "Nome", "CPF", "Telefone", "Email"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        for (Paciente p : pacientes) {
            Object[] linha = {
                p.getId(),
                p.getNome(),
                p.getCpf(),
                p.getTelefone(),
                p.getEmail()
            };
            modeloTabela.addRow(linha);
        }
        
        if (tabelaPacientes == null) {
            tabelaPacientes = new JTable(modeloTabela);
            tabelaPacientes.setFont(new Font("Roboto", Font.PLAIN, 16));
            tabelaPacientes.setRowHeight(40);
            tabelaPacientes.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 16));
            tabelaPacientes.setSelectionBackground(new Color(220, 240, 255));
            
            JScrollPane scroll = new JScrollPane(tabelaPacientes);
            scroll.setBounds(60, 480, 890, 180);
            pnlPrincipal.add(scroll);  // ✅ USA pnlPrincipal
            
        } else {
            modeloTabela.setRowCount(0);
            for (Paciente p : pacientes) {
                modeloTabela.addRow(new Object[]{
                    p.getId(), p.getNome(), p.getCpf(), p.getTelefone(), p.getEmail()
                });
            }
        }
    }
    
    private void cadastrarPaciente() {
        try {
            if (txtNome.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório!", 
                    "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtNome.requestFocus();
                return;
            }
            
            if (txtCPF.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "CPF é obrigatório!", 
                    "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtCPF.requestFocus();
                return;
            }
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date dataNasc = sdf.parse(txtDataNascimento.getText());
            
            Paciente paciente = new Paciente();
            paciente.setNome(txtNome.getText());
            paciente.setCpf(txtCPF.getText());
            paciente.setDataNascimento(dataNasc);
            paciente.setTelefone(txtTelefone.getText());
            paciente.setEmail(txtEmail.getText());
            paciente.setEndereco(txtEndereco.getText());
            
            boolean sucesso = pacienteDAO.salvar(paciente);
            
            if (sucesso) {
                limparCampos();
                carregarTabela();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao cadastrar: " + e.getMessage(), 
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void salvarPaciente() {
        if (pacienteEditando != null) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date dataNasc = sdf.parse(txtDataNascimento.getText());
                
                pacienteEditando.setNome(txtNome.getText());
                pacienteEditando.setCpf(txtCPF.getText());
                pacienteEditando.setDataNascimento(dataNasc);
                pacienteEditando.setTelefone(txtTelefone.getText());
                pacienteEditando.setEmail(txtEmail.getText());
                pacienteEditando.setEndereco(txtEndereco.getText());
                
                boolean sucesso = pacienteDAO.atualizar(pacienteEditando);
                
                if (sucesso) {
                    limparCampos();
                    pacienteEditando = null;
                    carregarTabela();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Erro ao salvar: " + e.getMessage(), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um paciente na tabela para editar!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void excluirPaciente() {
        if (pacienteEditando != null) {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Deseja realmente excluir este paciente?\n\n" +
                "Nome: " + pacienteEditando.getNome() + "\n" +
                "CPF: " + pacienteEditando.getCpf(),
                "Confirmar Exclusão", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                boolean sucesso = pacienteDAO.excluir(pacienteEditando.getId());
                
                if (sucesso) {
                    limparCampos();
                    pacienteEditando = null;
                    carregarTabela();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um paciente na tabela para excluir!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void buscarPaciente() {
        String busca = JOptionPane.showInputDialog(this, 
            "Digite o nome do paciente para buscar:");
        
        if (busca != null && !busca.isEmpty()) {
            List<Paciente> pacientes = pacienteDAO.buscarPorNome(busca);
            
            if (pacientes.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Nenhum paciente encontrado com o nome: " + busca, 
                    "Resultado da Busca", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    pacientes.size() + " paciente(s) encontrado(s)!", 
                    "Resultado da Busca", 
                    JOptionPane.INFORMATION_MESSAGE);
                carregarTabela();
            }
        }
    }
    
    private void editarPaciente() {
        int linhaSelecionada = tabelaPacientes.getSelectedRow();
        
        if (linhaSelecionada >= 0) {
            int id = (int) tabelaPacientes.getValueAt(linhaSelecionada, 0);
            pacienteEditando = pacienteDAO.buscarPorId(id);
            
            if (pacienteEditando != null) {
                txtNome.setText(pacienteEditando.getNome());
                txtCPF.setText(pacienteEditando.getCpf());
                
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                txtDataNascimento.setText(sdf.format(pacienteEditando.getDataNascimento()));
                
                txtTelefone.setText(pacienteEditando.getTelefone());
                txtEmail.setText(pacienteEditando.getEmail());
                txtEndereco.setText(pacienteEditando.getEndereco());
                
                JOptionPane.showMessageDialog(this, 
                    "Paciente carregado para edição!\nFaça as alterações e clique em 'Salvar'.", 
                    "Editar Paciente", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um paciente na tabela para editar!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtCPF.setText("");
        txtDataNascimento.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtEndereco.setText("");
    }
    
    private void abrirTela(String tela) {
        this.dispose();
        switch (tela) {
            case "Dashboard":
                new Dashboard().setVisible(true);
                break;
            case "Pacientes":
                new TelaPacientes().setVisible(true);
                break;
            case "Médicos":
                new TelaMedicos().setVisible(true);
                break;
            case "Consultas":
                new TelaAgenda().setVisible(true);
                break;
            case "Prontuários":
                new TelaProntuario().setVisible(true);
                break;
        }
    }
}