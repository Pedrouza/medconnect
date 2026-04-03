package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Paciente;

public class PacienteDAO {
    
    private Connection conexao;
    private ConexaoDB conexaoDB;
    
    public PacienteDAO() {
        this.conexaoDB = new ConexaoDB();
    }
    
    /**
     * Salvar novo paciente
     */
    public boolean salvar(Paciente paciente) {
        String sql = "INSERT INTO pacientes (nome, cpf, data_nascimento, telefone, email, endereco) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getCpf());
            stmt.setDate(3, new java.sql.Date(paciente.getDataNascimento().getTime()));
            stmt.setString(4, paciente.getTelefone());
            stmt.setString(5, paciente.getEmail());
            stmt.setString(6, paciente.getEndereco());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Paciente cadastrado com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(null, 
                    "CPF já cadastrado no sistema!", 
                    "Erro de Cadastro", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Erro ao salvar paciente: " + e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
    
    /**
     * Listar todos os pacientes
     */
    public List<Paciente> listarTodos() {
        String sql = "SELECT * FROM pacientes ORDER BY nome";
        List<Paciente> lista = new ArrayList<>();
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return lista;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Paciente paciente = new Paciente();
                paciente.setId(rs.getInt("id"));
                paciente.setNome(rs.getString("nome"));
                paciente.setCpf(rs.getString("cpf"));
                paciente.setDataNascimento(rs.getDate("data_nascimento"));
                paciente.setTelefone(rs.getString("telefone"));
                paciente.setEmail(rs.getString("email"));
                paciente.setEndereco(rs.getString("endereco"));
                lista.add(paciente);
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao listar pacientes: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
        
        return lista;
    }
    
    /**
     * Buscar paciente por ID
     */
    public Paciente buscarPorId(int id) {
        String sql = "SELECT * FROM pacientes WHERE id = ?";
        Paciente paciente = null;
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return null;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                paciente = new Paciente();
                paciente.setId(rs.getInt("id"));
                paciente.setNome(rs.getString("nome"));
                paciente.setCpf(rs.getString("cpf"));
                paciente.setDataNascimento(rs.getDate("data_nascimento"));
                paciente.setTelefone(rs.getString("telefone"));
                paciente.setEmail(rs.getString("email"));
                paciente.setEndereco(rs.getString("endereco"));
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao buscar paciente: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
        
        return paciente;
    }
    
    /**
     * Buscar paciente por nome (LIKE)
     */
    public List<Paciente> buscarPorNome(String nome) {
        String sql = "SELECT * FROM pacientes WHERE nome LIKE ? ORDER BY nome";
        List<Paciente> lista = new ArrayList<>();
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return lista;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Paciente paciente = new Paciente();
                paciente.setId(rs.getInt("id"));
                paciente.setNome(rs.getString("nome"));
                paciente.setCpf(rs.getString("cpf"));
                paciente.setDataNascimento(rs.getDate("data_nascimento"));
                paciente.setTelefone(rs.getString("telefone"));
                paciente.setEmail(rs.getString("email"));
                paciente.setEndereco(rs.getString("endereco"));
                lista.add(paciente);
            }
            
            rs.close();
            stmt.close();
            conexaoDB.closeConnection();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao buscar paciente: " + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
        
        return lista;
    }
    
    /**
     * Atualizar paciente
     */
    public boolean atualizar(Paciente paciente) {
        String sql = "UPDATE pacientes SET nome=?, cpf=?, data_nascimento=?, " +
                     "telefone=?, email=?, endereco=? WHERE id=?";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getCpf());
            stmt.setDate(3, new java.sql.Date(paciente.getDataNascimento().getTime()));
            stmt.setString(4, paciente.getTelefone());
            stmt.setString(5, paciente.getEmail());
            stmt.setString(6, paciente.getEndereco());
            stmt.setInt(7, paciente.getId());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Paciente atualizado com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(null, 
                    "CPF já cadastrado para outro paciente!", 
                    "Erro de Atualização", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Erro ao atualizar paciente: " + e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
    
    /**
     * Excluir paciente
     */
    public boolean excluir(int id) {
        String sql = "DELETE FROM pacientes WHERE id = ?";
        
        try {
            conexao = conexaoDB.getConnection();
            if (conexao == null) return false;
            
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, 
                    "Paciente excluído com sucesso!", 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            stmt.close();
            conexaoDB.closeConnection();
            
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("foreign key")) {
                JOptionPane.showMessageDialog(null, 
                    "Não é possível excluir paciente com consultas vinculadas!", 
                    "Erro de Exclusão", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Erro ao excluir paciente: " + e.getMessage(), 
                    "Erro", 
                    JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
    
    /**
     * Contar total de pacientes
     */
    public int contarTotal() {
        String sql = "SELECT COUNT(*) as total FROM pacientes";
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