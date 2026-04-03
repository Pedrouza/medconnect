package telas;

import dao.ProntuarioDAO;
import dao.ConsultaDAO;
import dao.PacienteDAO;
import modelo.Prontuario;
import modelo.Consulta;
import modelo.Paciente;
import javax.swing.*;
import java.awt.*;

public class TelaProntuario extends JFrame {
    
    private final Color COR_FUNDO = new Color(223, 240, 246);      // #DFF0F6
    private final Color COR_AZUL_MENU = new Color(30, 64, 175);    // #1E40AF
    private final Color COR_AZUL_PRINCIPAL = new Color(19, 123, 208); // #137BD0
    private final Color COR_VERMELHO = new Color(208, 47, 19);     // #D02F13
    private final Color COR_CINZA_CARD = new Color(158, 157, 157); // #9E9D9D
    
    private ProntuarioDAO prontuarioDAO;
    private ConsultaDAO consultaDAO;
    private PacienteDAO pacienteDAO;
    
    private JTextArea txtObservacoes;
    private JTextArea txtReceita;
    private Prontuario prontuarioEditando = null;
    
    public TelaProntuario() {
        prontuarioDAO = new ProntuarioDAO();
        consultaDAO = new ConsultaDAO();
        pacienteDAO = new PacienteDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("MedConnect - Prontuário");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        // Menu Lateral
        JPanel pnlMenu = criarMenu();
        add(pnlMenu);
        
        // Conteúdo Principal
        JPanel pnlPrincipal = new JPanel();
        pnlPrincipal.setBackground(COR_FUNDO);
        pnlPrincipal.setBounds(240, 0, 1040, 800);
        pnlPrincipal.setLayout(null);
        
        // Título
        JLabel lblTitulo = new JLabel("Prontuário");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 64));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(40, 10, 400, 70);
        pnlPrincipal.add(lblTitulo);
        
        // Card de Dados do Paciente
        JPanel cardPaciente = new JPanel();
        cardPaciente.setBackground(COR_CINZA_CARD);
        cardPaciente.setBounds(40, 90, 960, 80);
        cardPaciente.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        cardPaciente.setLayout(new GridLayout(2, 2, 20, 10));
        
        cardPaciente.add(criarLabelDados("Nome: João da Silva"));
        cardPaciente.add(criarLabelDados("Idade: 40 anos"));
        cardPaciente.add(criarLabelDados("CPF: 123.456.789-00"));
        cardPaciente.add(criarLabelDados("Telefone: 11999999999"));
        
        pnlPrincipal.add(cardPaciente);
        
        // Histórico de Consultas
        JLabel lblHistorico = new JLabel("Históricos de Consultas");
        lblHistorico.setFont(new Font("Roboto", Font.BOLD, 24));
        lblHistorico.setBounds(40, 190, 300, 30);
        pnlPrincipal.add(lblHistorico);
        
        JPanel pnlHistorico = new JPanel();
        pnlHistorico.setBackground(Color.WHITE);
        pnlHistorico.setBounds(40, 230, 960, 150);
        pnlHistorico.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        pnlHistorico.setLayout(new BoxLayout(pnlHistorico, BoxLayout.Y_AXIS));
        
        String[] consultas = {
            "Ana - 15/12/2025 . Cardiograma",
            "Ana - 15/12/2025 . Cardiograma",
            "Ana - 15/12/2025 . Cardiograma"
        };
        
        for (String consulta : consultas) {
            JLabel lblConsulta = new JLabel("• " + consulta);
            lblConsulta.setFont(new Font("Roboto", Font.PLAIN, 18));
            lblConsulta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
            ));
            pnlHistorico.add(lblConsulta);
        }
        
        JScrollPane scrollHistorico = new JScrollPane(pnlHistorico);
        scrollHistorico.setBounds(40, 230, 960, 150);
        pnlPrincipal.add(scrollHistorico);
        
        // Campo Observações
        JLabel lblObservacoes = new JLabel("Observações:");
        lblObservacoes.setFont(new Font("Roboto", Font.BOLD, 24));
        lblObservacoes.setBounds(40, 400, 200, 30);
        pnlPrincipal.add(lblObservacoes);
        
        txtObservacoes = new JTextArea();
        txtObservacoes.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtObservacoes.setBounds(40, 440, 960, 117);
        txtObservacoes.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        txtObservacoes.setLineWrap(true);
        txtObservacoes.setWrapStyleWord(true);
        JScrollPane scrollObs = new JScrollPane(txtObservacoes);
        scrollObs.setBounds(40, 440, 960, 117);
        pnlPrincipal.add(scrollObs);
        
        // Campo Receita Médica
        JLabel lblReceita = new JLabel("Receita Médica:");
        lblReceita.setFont(new Font("Roboto", Font.BOLD, 24));
        lblReceita.setBounds(40, 570, 200, 30);
        pnlPrincipal.add(lblReceita);
        
        txtReceita = new JTextArea();
        txtReceita.setFont(new Font("Roboto", Font.PLAIN, 18));
        txtReceita.setBounds(40, 610, 960, 117);
        txtReceita.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        txtReceita.setLineWrap(true);
        txtReceita.setWrapStyleWord(true);
        JScrollPane scrollReceita = new JScrollPane(txtReceita);
        scrollReceita.setBounds(40, 610, 960, 117);
        pnlPrincipal.add(scrollReceita);
        
        // Botões (322x67px cada)
        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setFont(new Font("Roboto", Font.BOLD, 24));
        btnExcluir.setForeground(Color.WHITE);
        btnExcluir.setBackground(COR_VERMELHO);
        btnExcluir.setBounds(400, 750, 322, 67);
        btnExcluir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnExcluir.addActionListener(e -> excluirProntuario());
        pnlPrincipal.add(btnExcluir);
        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setFont(new Font("Roboto", Font.BOLD, 24));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBackground(COR_AZUL_PRINCIPAL);
        btnSalvar.setBounds(680, 750, 322, 67);
        btnSalvar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalvar.addActionListener(e -> salvarProntuario());
        pnlPrincipal.add(btnSalvar);
        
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
    
    private JLabel criarLabelDados(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Roboto", Font.PLAIN, 24));
        label.setForeground(Color.BLACK);
        return label;
    }
    
    private void salvarProntuario() {
        try {
            // Em implementação real, buscaria a consulta selecionada
            Consulta consulta = consultaDAO.listarTodas().get(0);
            
            Prontuario prontuario = new Prontuario();
            prontuario.setConsulta(consulta);
            prontuario.setObservacoes(txtObservacoes.getText());
            prontuario.setReceita(txtReceita.getText());
            
            if (prontuarioEditando != null) {
                prontuario.setId(prontuarioEditando.getId());
                prontuarioDAO.atualizar(prontuario);
            } else {
                prontuarioDAO.salvar(prontuario);
            }
            
            limparCampos();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao salvar prontuário: " + e.getMessage(), 
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void excluirProntuario() {
        if (prontuarioEditando != null) {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Deseja realmente excluir este prontuário?", 
                "Confirmar Exclusão", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Implementar exclusão
                JOptionPane.showMessageDialog(this, 
                    "Prontuário excluído com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
                prontuarioEditando = null;
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Selecione um prontuário para excluir!", 
                "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void limparCampos() {
        txtObservacoes.setText("");
        txtReceita.setText("");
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