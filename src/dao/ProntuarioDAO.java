package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Prontuario;
import modelo.Consulta;

public class ProntuarioDAO {
    
    private Connection conexao;
    private ConexaoDB conexaoDB;
    private ConsultaDAO consultaDAO;
    
    public ProntuarioDAO() {
        this.conexaoDB = new ConexaoDB();
        this.consultaDAO = new ConsultaDAO();
    }
    
    public boolean salvar(Prontuario prontuario) {
        String sql = "INSERT INTO prontuarios (id_consulta, observacoes, receita) " +
                     "VALUES (?, ?, ?)";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, prontuario.getConsulta().getId());
            stmt.setString(2, prontuario.getObservacoes());
            stmt.setString(3, prontuario.getReceita());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Prontuário salvo com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao salvar prontuário: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    public Prontuario buscarPorConsulta(int idConsulta) {
        String sql = "SELECT * FROM prontuarios WHERE id_consulta = ?";
        Prontuario prontuario = null;
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return null;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, idConsulta);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                prontuario = new Prontuario();
                prontuario.setId(rs.getInt("id"));
                prontuario.setConsulta(consultaDAO.buscarPorId(rs.getInt("id_consulta")));
                prontuario.setObservacoes(rs.getString("observacoes"));
                prontuario.setReceita(rs.getString("receita"));
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return prontuario;
    }
    
    public boolean atualizar(Prontuario prontuario) {
        String sql = "UPDATE prontuarios SET observacoes=?, receita=? WHERE id=?";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, prontuario.getObservacoes());
            stmt.setString(2, prontuario.getReceita());
            stmt.setInt(3, prontuario.getId());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Prontuário atualizado com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao atualizar prontuário: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}