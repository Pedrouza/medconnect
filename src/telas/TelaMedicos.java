package telas;

import dao.MedicoDAO;
import modelo.Medico;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaMedicos extends JFrame {
    
    private final Color COR_FUNDO = new Color(223, 240, 246);
    private final Color COR_AZUL_MENU = new Color(30, 64, 175);
    private final Color COR_AZUL_PRINCIPAL = new Color(19, 123, 208);
    private final Color COR_VERDE = new Color(16, 185, 129);
    private final Color COR_VERMELHO = new Color(208, 47, 19);
    private final Color COR_CINZA = new Color(240, 240, 240);
    
    // ✅ VARIÁVEIS DE INSTÂNCIA
    private JPanel pnlPrincipal;
    private JTextField txtNome, txtCRM, txtEspecialidade, txtHorarios;
    private JTextArea txtEndereco;
    private JTable tabelaMedicos;
    private DefaultTableModel modeloTabela;
    private Medico medicoEditando = null;
    private MedicoDAO medicoDAO;
    
    public TelaMedicos() {
        medicoDAO = new MedicoDAO();
        initComponents();      // ✅ PRIMEIRO inicializa componentes
        carregarTabela();      // ✅ DEPOIS carrega dados
    }
    
    private void initComponents() {
        setTitle("MedConnect - Médicos");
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
        btnEditar.addActionListener(e -> editarMedico());
        pnlPrincipal.add(btnEditar);
        
        JLabel lblTitulo = new JLabel("Médicos");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 64));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(280, 10, 400, 70);
        pnlPrincipal.add(lblTitulo);
        
        // Formulário
        int labelX = 60, labelY = 110, campoX = 60, campoY = 145;
        
        // Nome Completo
        JLabel lblNome = new JLabel("Nome Completo");
        lblNome.setFont(new Font("Roboto", Font.BOLD, 20));
        lblNome.setBounds(labelX, labelY, 300, 30);
        pnlPrincipal.add(lblNome);
        
        txtNome = new JTextField();
        txtNome.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtNome.setBounds(campoX, campoY, 890, 43);
        txtNome.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtNome);
        
        // CRM
        JLabel lblCRM = new JLabel("CRM");
        lblCRM.setFont(new Font("Roboto", Font.BOLD, 20));
        lblCRM.setBounds(labelX, labelY + 65, 300, 30);
        pnlPrincipal.add(lblCRM);
        
        txtCRM = new JTextField();
        txtCRM.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtCRM.setBounds(campoX, campoY + 65, 890, 43);
        txtCRM.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtCRM);
        
        // Especialidade
        JLabel lblEspecialidade = new JLabel("Especialidade");
        lblEspecialidade.setFont(new Font("Roboto", Font.BOLD, 20));
        lblEspecialidade.setBounds(labelX, labelY + 130, 300, 30);
        pnlPrincipal.add(lblEspecialidade);
        
        txtEspecialidade = new JTextField();
        txtEspecialidade.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtEspecialidade.setBounds(campoX, campoY + 130, 890, 43);
        txtEspecialidade.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtEspecialidade);
        
        // Horários
        JLabel lblHorarios = new JLabel("Horários");
        lblHorarios.setFont(new Font("Roboto", Font.BOLD, 20));
        lblHorarios.setBounds(labelX, labelY + 195, 300, 30);
        pnlPrincipal.add(lblHorarios);
        
        txtHorarios = new JTextField();
        txtHorarios.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtHorarios.setBounds(campoX, campoY + 195, 890, 43);
        txtHorarios.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        pnlPrincipal.add(txtHorarios);
        
        // Endereço
        JLabel lblEndereco = new JLabel("Endereço");
        lblEndereco.setFont(new Font("Roboto", Font.BOLD, 20));
        lblEndereco.setBounds(labelX, labelY + 260, 300, 30);
        pnlPrincipal.add(lblEndereco);
        
        txtEndereco = new JTextArea();
        txtEndereco.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtEndereco.setBounds(campoX, campoY + 260, 890, 80);
        txtEndereco.setBorder(BorderFactory.createLineBorder(new Color(209, 221, 239), 2));
        txtEndereco.setLineWrap(true);
        JScrollPane scrollEndereco = new JScrollPane(txtEndereco);
        scrollEndereco.setBounds(campoX, campoY + 260, 890, 80);
        pnlPrincipal.add(scrollEndereco);
        
        // Botões de Ação (300x65px cada)
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setFont(new Font("Roboto", Font.BOLD, 24));
        btnExcluir.setForeground(Color.WHITE);
        btnExcluir.setBackground(COR_VERMELHO);
        btnExcluir.setBounds(60, 680, 200, 65);
        btnExcluir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnExcluir.addActionListener(e -> excluirMedico());
        pnlPrincipal.add(btnExcluir);
        
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setBackground(COR_VERDE);
        btnCadastrar.setBounds(290, 680, 200, 65);
        btnCadastrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCadastrar.addActionListener(e -> cadastrarMedico());
        pnlPrincipal.add(btnCadastrar);
        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBackground(COR_AZUL_PRINCIPAL);
        btnSalvar.setBounds(520, 680, 200, 65);
        btnSalvar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalvar.addActionListener(e -> salvarMedico());
        pnlPrincipal.add(btnSalvar);
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnBuscar.setForeground(Color.BLACK);
        btnBuscar.setBackground(COR_CINZA);
        btnBuscar.setBounds(750, 680, 200, 65);
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(e -> buscarMedico());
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
        List<Medico> medicos = medicoDAO.listarTodos();
        
        String[] colunas = {"ID", "Nome", "CRM", "Especialidade", "Horários"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        for (Medico m : medicos) {
            Object[] linha = {
                m.getId(),
                m.getNome(),
                m.getCrm(),
                m.getEspecialidade(),
                m.getHorarioAtendimento()
            };
            modeloTabela.addRow(linha);
        }
        
        if (tabelaMedicos == null) {
            tabelaMedicos = new JTable(modeloTabela);
            tabelaMedicos.setFont(new Font("Roboto", Font.PLAIN, 16));
            tabelaMedicos.setRowHeight(40);
            tabelaMedicos.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 16));
            tabelaMedicos.setSelectionBackground(new Color(220, 240, 255));
            
            JScrollPane scroll = new JScrollPane(tabelaMedicos);
            scroll.setBounds(60, 480, 890, 180);
            pnlPrincipal.add(scroll);  // ✅ USA pnlPrincipal
            
        } else {
            modeloTabela.setRowCount(0);
            for (Medico m : medicos) {
                modeloTabela.addRow(new Object[]{
                    m.getId(), m.getNome(), m.getCrm(), 
                    m.getEspecialidade(), m.getHorarioAtendimento()
                });
            }
        }
    }
    
    private void cadastrarMedico() {
        try {
            if (txtNome.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório!", 
                    "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtNome.requestFocus();
                return;
            }
            
            if (txtCRM.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "CRM é obrigatório!", 
                    "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtCRM.requestFocus();
                return;
            }
            
            Medico medico = new Medico();
            medico.setNome(txtNome.getText());
            medico.setCrm(txtCRM.getText());
            medico.setEspecialidade(txtEspecialidade.getText());
            medico.setHorarioAtendimento(txtHorarios.getText());
            
            boolean sucesso = medicoDAO.salvar(medico);
            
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
    
    private void salvarMedico() {
        if (medicoEditando != null) {
            try {
                medicoEditando.setNome(txtNome.getText());
                medicoEditando.setCrm(txtCRM.getText());
                medicoEditando.setEspecialidade(txtEspecialidade.getText());
                medicoEditando.setHorarioAtendimento(txtHorarios.getText());
                
                boolean sucesso = medicoDAO.atualizar(medicoEditando);
                
                if (sucesso) {
                    limparCampos();
                    medicoEditando = null;
                    carregarTabela();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Erro ao salvar: " + e.getMessage(), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um médico na tabela para editar!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void excluirMedico() {
        if (medicoEditando != null) {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Deseja realmente excluir este médico?\n\n" +
                "Nome: " + medicoEditando.getNome() + "\n" +
                "CRM: " + medicoEditando.getCrm(),
                "Confirmar Exclusão", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                boolean sucesso = medicoDAO.excluir(medicoEditando.getId());
                
                if (sucesso) {
                    limparCampos();
                    medicoEditando = null;
                    carregarTabela();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um médico na tabela para excluir!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void buscarMedico() {
        String busca = JOptionPane.showInputDialog(this, 
            "Digite o nome ou especialidade do médico:");
        
        if (busca != null && !busca.isEmpty()) {
            List<Medico> medicos = medicoDAO.listarTodos();
            int encontrados = 0;
            
            for (Medico m : medicos) {
                if (m.getNome().toLowerCase().contains(busca.toLowerCase()) ||
                    m.getEspecialidade().toLowerCase().contains(busca.toLowerCase())) {
                    encontrados++;
                }
            }
            
            if (encontrados == 0) {
                JOptionPane.showMessageDialog(this, 
                    "Nenhum médico encontrado!", 
                    "Resultado da Busca", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    encontrados + " médico(s) encontrado(s)!", 
                    "Resultado da Busca", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void editarMedico() {
        int linhaSelecionada = tabelaMedicos.getSelectedRow();
        
        if (linhaSelecionada >= 0) {
            int id = (int) tabelaMedicos.getValueAt(linhaSelecionada, 0);
            medicoEditando = medicoDAO.buscarPorId(id);
            
            if (medicoEditando != null) {
                txtNome.setText(medicoEditando.getNome());
                txtCRM.setText(medicoEditando.getCrm());
                txtEspecialidade.setText(medicoEditando.getEspecialidade());
                txtHorarios.setText(medicoEditando.getHorarioAtendimento());
                
                JOptionPane.showMessageDialog(this, 
                    "Médico carregado para edição!\nFaça as alterações e clique em 'Salvar'.", 
                    "Editar Médico", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um médico na tabela para editar!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtCRM.setText("");
        txtEspecialidade.setText("");
        txtHorarios.setText("");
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