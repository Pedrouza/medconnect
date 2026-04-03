package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Consulta;
import modelo.Paciente;
import modelo.Medico;

public class ConsultaDAO {
    
    private Connection conexao;
    private ConexaoDB conexaoDB;
    private PacienteDAO pacienteDAO;
    private MedicoDAO medicoDAO;
    
    public ConsultaDAO() {
        this.conexaoDB = new ConexaoDB();
        this.pacienteDAO = new PacienteDAO();
        this.medicoDAO = new MedicoDAO();
    }
    
    public boolean salvar(Consulta consulta) {
        String sql = "INSERT INTO consultas (id_paciente, id_medico, data_hora, motivo) " +
                     "VALUES (?, ?, ?, ?)";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, consulta.getPaciente().getId());
            stmt.setInt(2, consulta.getMedico().getId());
            stmt.setTimestamp(3, new java.sql.Timestamp(consulta.getDataHora().getTime()));
            stmt.setString(4, consulta.getMotivo());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Consulta agendada com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao agendar consulta: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    public List<Consulta> listarTodas() {
        String sql = "SELECT * FROM consultas ORDER BY data_hora DESC";
        List<Consulta> lista = new ArrayList<>();
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return lista;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Consulta consulta = new Consulta();
                consulta.setId(rs.getInt("id"));
                consulta.setPaciente(pacienteDAO.buscarPorId(rs.getInt("id_paciente")));
                consulta.setMedico(medicoDAO.buscarPorId(rs.getInt("id_medico")));
                consulta.setDataHora(rs.getTimestamp("data_hora"));
                consulta.setMotivo(rs.getString("motivo"));
                lista.add(consulta);
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return lista;
    }
    
    // ✅ MÉTODO ADICIONADO - BUSCAR POR ID
    public Consulta buscarPorId(int id) {
        String sql = "SELECT * FROM consultas WHERE id = ?";
        Consulta consulta = null;
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return null;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                consulta = new Consulta();
                consulta.setId(rs.getInt("id"));
                
                // Buscar paciente e médico relacionados
                consulta.setPaciente(pacienteDAO.buscarPorId(rs.getInt("id_paciente")));
                consulta.setMedico(medicoDAO.buscarPorId(rs.getInt("id_medico")));
                consulta.setDataHora(rs.getTimestamp("data_hora"));
                consulta.setMotivo(rs.getString("motivo"));
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao buscar consulta: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        
        return consulta;
    }
    
    public boolean excluir(int id) {
        String sql = "DELETE FROM consultas WHERE id = ?";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Consulta cancelada com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("foreign key")) {
                JOptionPane.showMessageDialog(null, 
                    "Não é possível excluir consulta com prontuário vinculado!", 
                    "Erro de Exclusão", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Erro ao cancelar consulta: " + e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
    
    public int contarConsultasHoje() {
        String sql = "SELECT COUNT(*) as total FROM consultas WHERE DATE(data_hora) = CURDATE()";
        int total = 0;
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return 0;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                total = rs.getInt("total");
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
}