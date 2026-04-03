package telas;

import dao.PacienteDAO;
import dao.MedicoDAO;
import dao.ConsultaDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame {
    
    private final Color COR_FUNDO = new Color(223, 240, 246);
    private final Color COR_AZUL_MENU = new Color(30, 64, 175);
    private final Color COR_AZUL_PRINCIPAL = new Color(19, 123, 208);
    private final Color COR_VERDE = new Color(16, 185, 129);
    private final Color COR_FUNDO_TABELA = new Color(255, 246, 246);
    
    private JLabel lblTotalPacientes;
    private JLabel lblTotalMedicos;
    private JLabel lblConsultasHoje;
    private JLabel lblPendentes;
    
    private PacienteDAO pacienteDAO;
    private MedicoDAO medicoDAO;
    private ConsultaDAO consultaDAO;
    
    public Dashboard() {
        pacienteDAO = new PacienteDAO();
        medicoDAO = new MedicoDAO();
        consultaDAO = new ConsultaDAO();
        initComponents();
        carregarDados();
    }
    
    private void initComponents() {
        setTitle("MedConnect - Dashboard");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        // Menu Lateral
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
        
        add(pnlMenu);
        
        // Conteúdo Principal
        JPanel pnlPrincipal = new JPanel();
        pnlPrincipal.setBackground(COR_FUNDO);
        pnlPrincipal.setBounds(240, 0, 1040, 800);
        pnlPrincipal.setLayout(null);
        
        // Título Dashboard
        JLabel lblTitulo = new JLabel("Dashboard");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 64));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(280, 20, 400, 80);
        pnlPrincipal.add(lblTitulo);
        
        // Cards de Estatísticas
        lblTotalPacientes = criarCard(pnlPrincipal, "Total Paciente:", "0", 40, 120);
        lblTotalMedicos = criarCard(pnlPrincipal, "Total Médico:", "0", 600, 120);
        lblConsultasHoje = criarCard(pnlPrincipal, "Consultas hoje:", "0", 40, 260);
        lblPendentes = criarCard(pnlPrincipal, "Pendentes:", "0", 600, 260);
        
        // Tabela de Consultas
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(40, 420, 960, 250);
        
        String[] colunas = {"Paciente", "Horário", "Data", "Médico"};
        Object[][] dados = carregarConsultasTabela();
        
        JTable tabela = new JTable(dados, colunas);
        tabela.setFont(new Font("Roboto", Font.PLAIN, 18));
        tabela.setRowHeight(50);
        tabela.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 24));
        tabela.getTableHeader().setBackground(COR_FUNDO_TABELA);
        tabela.setSelectionBackground(new Color(220, 240, 255));
        tabela.setBorder(BorderFactory.createLineBorder(new Color(229, 231, 235), 1));
        scrollPane.setViewportView(tabela);
        pnlPrincipal.add(scrollPane);
        
        // Botões de Ação Rápida
        JButton btnNovoPaciente = new JButton("<html>+ Novo<br>Paciente</html>");
        btnNovoPaciente.setFont(new Font("Roboto", Font.BOLD, 28));
        btnNovoPaciente.setForeground(Color.WHITE);
        btnNovoPaciente.setBackground(COR_VERDE);
        btnNovoPaciente.setBounds(200, 690, 280, 110);
        btnNovoPaciente.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNovoPaciente.addActionListener(e -> abrirTela("Pacientes"));
        pnlPrincipal.add(btnNovoPaciente);
        
        JButton btnAgendar = new JButton("Agendar");
        btnAgendar.setFont(new Font("Roboto", Font.BOLD, 28));
        btnAgendar.setForeground(Color.WHITE);
        btnAgendar.setBackground(COR_VERDE);
        btnAgendar.setBounds(560, 690, 280, 110);
        btnAgendar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAgendar.addActionListener(e -> abrirTela("Consultas"));
        pnlPrincipal.add(btnAgendar);
        
        add(pnlPrincipal);
    }
    
    private JLabel criarCard(JPanel parent, String titulo, String valor, int x, int y) {
        JPanel card = new JPanel();
        card.setBackground(COR_AZUL_PRINCIPAL);
        card.setBounds(x, y, 541, 121);
        card.setLayout(null);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Roboto", Font.PLAIN, 32));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(20, 15, 300, 40);
        card.add(lblTitulo);
        
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Roboto", Font.BOLD, 61));
        lblValor.setForeground(Color.WHITE);
        lblValor.setBounds(20, 50, 300, 60);
        
        card.add(lblValor);
        parent.add(card);
        
        return lblValor; // Retorna o label do valor para atualização posterior
    }
    
    private Object[][] carregarConsultasTabela() {
        // Carregar consultas do banco para a tabela
        // Implementação simplificada
        return new Object[][]{
            {"Ana Silva", "08:00", "15/12", "Dra. Mei Lima"},
            {"Cleber Purificação", "10:00", "16/12", "Dra. Ambrósio Fagundes"},
            {"Paulo Mendes", "10:00", "17/12", "Dra. Mei Lima"}
        };
    }
    
    private void carregarDados() {
        // ✅ ATUALIZAR DADOS DIRETAMENTE NAS VARIÁVEIS
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                return null;
            }
            
            @Override
            protected void done() {
                try {
                    // Atualizar cards com dados do banco
                    int totalPacientes = pacienteDAO.contarTotal();
                    int totalMedicos = medicoDAO.contarTotal();
                    int consultasHoje = consultaDAO.contarConsultasHoje();
                    int pendentes = 2; // Simulação
                    
                    lblTotalPacientes.setText(String.valueOf(totalPacientes));
                    lblTotalMedicos.setText(String.valueOf(totalMedicos));
                    lblConsultasHoje.setText(String.valueOf(consultasHoje));
                    lblPendentes.setText(String.valueOf(pendentes));
                    
                } catch (Exception e) {
                    e.printStackTrace();
                    // Em caso de erro, mostrar valores padrão
                    lblTotalPacientes.setText("0");
                    lblTotalMedicos.setText("0");
                    lblConsultasHoje.setText("0");
                    lblPendentes.setText("0");
                }
            }
        };
        worker.execute();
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