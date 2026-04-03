package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Medico;

public class MedicoDAO {
    
    private Connection conexao;
    private ConexaoDB conexaoDB;
    
    public MedicoDAO() {
        this.conexaoDB = new ConexaoDB();
    }
    
    public boolean salvar(Medico medico) {
        String sql = "INSERT INTO medicos (nome, crm, especialidade, horario_atendimento) " +
                     "VALUES (?, ?, ?, ?)";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getCrm());
            stmt.setString(3, medico.getEspecialidade());
            stmt.setString(4, medico.getHorarioAtendimento());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Médico cadastrado com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(null, 
                    "CRM já cadastrado no sistema!", 
                    "Erro de Cadastro", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Erro ao salvar médico: " + e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
    
    public List<Medico> listarTodos() {
        String sql = "SELECT * FROM medicos ORDER BY nome";
        List<Medico> lista = new ArrayList<>();
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return lista;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Medico medico = new Medico();
                medico.setId(rs.getInt("id"));
                medico.setNome(rs.getString("nome"));
                medico.setCrm(rs.getString("crm"));
                medico.setEspecialidade(rs.getString("especialidade"));
                medico.setHorarioAtendimento(rs.getString("horario_atendimento"));
                lista.add(medico);
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao listar médicos: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
        
        return lista;
    }
    
    public Medico buscarPorId(int id) {
        String sql = "SELECT * FROM medicos WHERE id = ?";
        Medico medico = null;
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return null;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                medico = new Medico();
                medico.setId(rs.getInt("id"));
                medico.setNome(rs.getString("nome"));
                medico.setCrm(rs.getString("crm"));
                medico.setEspecialidade(rs.getString("especialidade"));
                medico.setHorarioAtendimento(rs.getString("horario_atendimento"));
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return medico;
    }
    
    public boolean atualizar(Medico medico) {
        String sql = "UPDATE medicos SET nome=?, crm=?, especialidade=?, " +
                     "horario_atendimento=? WHERE id=?";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getCrm());
            stmt.setString(3, medico.getEspecialidade());
            stmt.setString(4, medico.getHorarioAtendimento());
            stmt.setInt(5, medico.getId());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Médico atualizado com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao atualizar médico: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    public boolean excluir(int id) {
        String sql = "DELETE FROM medicos WHERE id = ?";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Médico excluído com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("foreign key")) {
                JOptionPane.showMessageDialog(null, 
                    "Não é possível excluir médico com consultas vinculadas!", 
                    "Erro de Exclusão", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Erro ao excluir médico: " + e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
    
    public int contarTotal() {
        String sql = "SELECT COUNT(*) as total FROM medicos";
        int total = 0;
        
        try {
            conexao = conexaoDB.getConnection();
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