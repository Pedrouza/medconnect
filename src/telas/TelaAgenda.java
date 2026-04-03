package telas;

import dao.ConsultaDAO;
import dao.PacienteDAO;
import dao.MedicoDAO;
import modelo.Consulta;
import modelo.Paciente;
import modelo.Medico;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TelaAgenda extends JFrame {
    
    private final Color COR_FUNDO = new Color(223, 240, 246);      // #DFF0F6
    private final Color COR_AZUL_MENU = new Color(30, 64, 175);    // #1E40AF
    private final Color COR_AZUL_PRINCIPAL = new Color(19, 123, 208); // #137BD0
    private final Color COR_VERDE = new Color(62, 125, 46);        // #3E7D2E
    private final Color COR_VERMELHO = new Color(119, 18, 18);     // #771212
    private final Color COR_AZUL_MEDIO = new Color(99, 147, 186);  // #6393BA
    
    private ConsultaDAO consultaDAO;
    private PacienteDAO pacienteDAO;
    private MedicoDAO medicoDAO;
    
    public TelaAgenda() {
        consultaDAO = new ConsultaDAO();
        pacienteDAO = new PacienteDAO();
        medicoDAO = new MedicoDAO();
        initComponents();
        carregarConsultas();
    }
    
    private void initComponents() {
        setTitle("MedConnect - Agenda");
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
        
        // Título e Botão
        JLabel lblTitulo = new JLabel("Agenda");
        lblTitulo.setFont(new Font("Roboto", Font.BOLD, 64));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(40, 10, 300, 70);
        pnlPrincipal.add(lblTitulo);
        
        JButton btnAgendar = new JButton("Agendar Consulta");
        btnAgendar.setFont(new Font("Roboto", Font.BOLD, 28));
        btnAgendar.setForeground(Color.WHITE);
        btnAgendar.setBackground(COR_AZUL_PRINCIPAL);
        btnAgendar.setBounds(670, 20, 331, 86);
        btnAgendar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAgendar.addActionListener(e -> agendarConsulta());
        pnlPrincipal.add(btnAgendar);
        
        // Grade da Agenda
        String[] dias = {"Seg", "Ter", "Qua", "Qui", "Sex", "Sáb"};
        String[] horarios = {"08:00", "09:00", "10:00", "11:00", "12:00", "13:00", 
                            "14:00", "15:00", "16:00", "17:00", "18:00", "19:00"};
        
        int startX = 40;
        int startY = 100;
        int colWidth = 160;
        int rowHeight = 50;
        
        // Cabeçalho dos dias
        for (int i = 0; i < dias.length; i++) {
            JLabel lblDia = new JLabel(dias[i] + " 15/12");
            lblDia.setFont(new Font("Roboto", Font.BOLD, 20));
            lblDia.setHorizontalAlignment(SwingConstants.CENTER);
            lblDia.setBounds(startX + 80 + (i * colWidth), startY, colWidth, 40);
            pnlPrincipal.add(lblDia);
        }
        
        // Coluna de horários e células
        for (int h = 0; h < horarios.length; h++) {
            // Horário
            JLabel lblHora = new JLabel(horarios[h]);
            lblHora.setFont(new Font("Roboto", Font.BOLD, 20));
            lblHora.setBounds(startX, startY + 40 + (h * rowHeight), 80, rowHeight);
            pnlPrincipal.add(lblHora);
            
            // Células
            for (int d = 0; d < dias.length; d++) {
                JPanel cell = new JPanel();
                cell.setBackground(Color.WHITE);
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                cell.setBounds(startX + 80 + (d * colWidth), startY + 40 + (h * rowHeight), 
                              colWidth - 10, rowHeight);
                pnlPrincipal.add(cell);
            }
        }
        
        // Adicionar consultas do banco
        adicionarConsultasDoBanco(pnlPrincipal, startX, startY, colWidth, rowHeight);
        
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
    
    private void carregarConsultas() {
        // Carrega consultas do banco de dados
    }
    
    private void adicionarConsultasDoBanco(JPanel parent, int startX, int startY, 
                                           int colWidth, int rowHeight) {
        List<Consulta> consultas = consultaDAO.listarTodas();
        SimpleDateFormat sdfDia = new SimpleDateFormat("EEEE");
        SimpleDateFormat sdfHora = new SimpleDateFormat("HH");
        
        for (Consulta c : consultas) {
            try {
                Date dataHora = c.getDataHora();
                String diaSemana = sdfDia.format(dataHora).substring(0, 3).toUpperCase();
                int hora = Integer.parseInt(sdfHora.format(dataHora));
                
                // Determinar coluna do dia
                int diaCol = 0;
                if (diaSemana.equals("SEG")) diaCol = 0;
                else if (diaSemana.equals("TER")) diaCol = 1;
                else if (diaSemana.equals("QUA")) diaCol = 2;
                else if (diaSemana.equals("QUI")) diaCol = 3;
                else if (diaSemana.equals("SEX")) diaCol = 4;
                else if (diaSemana.equals("SÁB")) diaCol = 5;
                
                // Determinar linha da hora
                int horaRow = hora - 8;
                if (horaRow < 0 || horaRow > 11) continue;
                
                // Cor baseada no tipo de consulta
                Color cor = COR_AZUL_MEDIO;
                String motivo = c.getMotivo().toLowerCase();
                if (motivo.contains("check-up") || motivo.contains("rotina")) {
                    cor = COR_VERDE;
                } else if (motivo.contains("exame") || motivo.contains("procedimento")) {
                    cor = COR_VERMELHO;
                }
                
                // Criar bloco da consulta
                String texto = c.getPaciente().getNome() + "\n" +
                              sdfHora.format(dataHora) + ":00/" + 
                              (hora + 1) + ":00\n" + c.getMotivo();
                
                adicionarConsulta(parent, texto, 
                    startX + 80 + (diaCol * colWidth), 
                    startY + 40 + (horaRow * rowHeight), 
                    colWidth - 10, rowHeight * 2, cor);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    private void adicionarConsulta(JPanel parent, String texto, int x, int y, 
                                   int width, int height, Color cor) {
        JPanel consulta = new JPanel();
        consulta.setBackground(cor);
        consulta.setBounds(x, y, width, height);
        consulta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        consulta.setLayout(new BorderLayout());
        consulta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel lblTexto = new JLabel("<html><div style='text-align: center;'>" + 
                                    texto.replace("\n", "<br>") + "</div></html>");
        lblTexto.setFont(new Font("Roboto", Font.PLAIN, 12));
        lblTexto.setHorizontalAlignment(SwingConstants.CENTER);
        consulta.add(lblTexto);
        
        // Clique para ver prontuário
        consulta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new TelaProntuario().setVisible(true);
            }
        });
        
        parent.add(consulta);
    }
    
    private void agendarConsulta() {
        // Dialogo simplificado para agendamento
        JComboBox<Paciente> comboPaciente = new JComboBox<>();
        List<Paciente> pacientes = pacienteDAO.listarTodos();
        for (Paciente p : pacientes) {
            comboPaciente.addItem(p);
        }
        
        JComboBox<Medico> comboMedico = new JComboBox<>();
        List<Medico> medicos = medicoDAO.listarTodos();
        for (Medico m : medicos) {
            comboMedico.addItem(m);
        }
        
        JTextField txtData = new JTextField("2025-12-15");
        JTextField txtHora = new JTextField("09:00");
        JTextField txtMotivo = new JTextField("Consulta de rotina");
        
        Object[] message = {
            "Paciente:", comboPaciente,
            "Médico:", comboMedico,
            "Data (AAAA-MM-DD):", txtData,
            "Hora (HH:MM):", txtHora,
            "Motivo:", txtMotivo
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, 
            "Agendar Nova Consulta", 
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);
        
        if (option == JOptionPane.OK_OPTION) {
            try {
                Paciente paciente = (Paciente) comboPaciente.getSelectedItem();
                Medico medico = (Medico) comboMedico.getSelectedItem();
                
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date dataHora = sdf.parse(txtData.getText() + " " + txtHora.getText());
                
                Consulta consulta = new Consulta();
                consulta.setPaciente(paciente);
                consulta.setMedico(medico);
                consulta.setDataHora(dataHora);
                consulta.setMotivo(txtMotivo.getText());
                
                consultaDAO.salvar(consulta);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Erro ao agendar: " + e.getMessage(), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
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