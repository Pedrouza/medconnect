package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexaoDB {
    
    // Configurações do banco de dados
    private static final String URL = "jdbc:mysql://localhost:3306/medconnect";
    private static final String USER = "root";
    private static final String PASSWORD = "12345"; // ← COLOQUE SUA SENHA AQUI
    
    private Connection conexao;
    
    /**
     * Método para estabelecer conexão com o banco
     */
    public Connection getConnection() {
        try {
            // Carrega o driver do MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Estabelece a conexão
            conexao = DriverManager.getConnection(URL, USER, PASSWORD);
            
            System.out.println("Conexão com banco de dados estabelecida com sucesso!");
            return conexao;
            
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Driver do MySQL não encontrado!\n" + 
                "Adicione o mysql-connector-java.jar nas bibliotecas do projeto.\n\n" + 
                "Erro: " + e.getMessage(), 
                "Erro de Conexão", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao conectar com banco de dados!\n\n" +
                "Verifique se:\n" +
                "1. MySQL está rodando\n" +
                "2. Banco 'medconnect' existe (execute o arquivo SQL)\n" +
                "3. Usuário e senha estão corretos\n\n" +
                "Erro: " + e.getMessage(), 
                "Erro de Conexão", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Método para fechar a conexão
     */
    public void closeConnection() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                System.out.println("✅ Conexão fechada com sucesso!");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Testar conexão
     */
    public boolean testarConexao() {
        Connection conn = getConnection();
        if (conn != null) {
            closeConnection();
            return true;
        }
        return false;
    }
}