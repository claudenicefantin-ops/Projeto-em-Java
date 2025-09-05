
 
package locadora.dao;

/**
 *
 ** @author Renisson Souza
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import locadora.model.Filme;

public class FilmeDAO {
    
    public void cadastrarFilme(Filme filme) throws ExceptionDAO {
        
        String sql = "insert into filme (titulo, genero, sinopse, duracao) value (?,?,?,?)";
        PreparedStatement pStatement = null;
        Connection connection = null;
        
        try {
            connection = new ConnectionMVC().getConnection();
            pStatement = connection.prepareStatement(sql);
            pStatement.setString(1, filme.getTitulo());
            pStatement.setString(2, filme.getGenero());
            pStatement.setString(3, filme.getSinopse());
            pStatement.setInt(4, filme.getDuracao());
            pStatement.execute();
        
        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar filme: " + e);
        } finally {
        
            try {
                if (pStatement != null) {pStatement.close();}
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar o Statement: " + e);
            } try {
                if (connection != null) {connection.close();}                
            } catch (SQLException e) {
                throw new ExceptionDAO ("Erro ao fechar a conexão: " + e);
            }
        }              
    }    

    public ArrayList<Filme> listarFilmes(String nome) throws ExceptionDAO {
        String sql = "select * from filme where titulo like '%" + nome + "%' order by titulo";
        
        Connection connection = null;
        PreparedStatement pStatement = null;
        ArrayList<Filme> filmes = null;
        
        try {
            connection = new ConnectionMVC().getConnection();
            pStatement = connection.prepareStatement(sql);
            ResultSet rs = pStatement.executeQuery(sql);
            
            if(rs!=null){
                filmes = new ArrayList<>();
                while (rs.next()) {
                    Filme filme = new Filme();
                    filme.setCodFilme(rs.getInt("CodFilme"));
                    filme.setTitulo(rs.getString("Titulo"));
                    filme.setGenero(rs.getString("Genero"));
                    filme.setSinopse(rs.getString("Sinopse"));
                    filme.setDuracao(rs.getInt("Duracao"));
                    filmes.add(filme);  
                }
            }   
        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao consultar Filmes: " + e);
        } finally {
            try {
                if(pStatement!=null) {pStatement.close();}
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar o pStatement: " + e);
            }
            try {
                if(connection!=null) {connection.close();}
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar a conexão: " + e);
            }
        }
        return filmes;
    }

    public void alterarFilme(Filme filme) throws ExceptionDAO {
        String sql = "Update Filme set titulo = ?, genero = ?, sinopse = ?, duracao = ? where codFilme = ?";
        PreparedStatement pStatement = null;
        Connection connection = null;
        
        try {
            
            connection = new ConnectionMVC().getConnection();
            pStatement = connection.prepareStatement(sql);
            pStatement.setString(1, filme.getTitulo());
            pStatement.setString(2, filme.getGenero());
            pStatement.setString(3, filme.getSinopse());
            pStatement.setInt(4, filme.getDuracao());
            pStatement.setInt(5, filme.getCodFilme());
            pStatement.execute();
            
        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao alterar Filme: " + e);
        } finally {
            try {
                if(pStatement!=null) {pStatement.close();}
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar o pStatement: " + e);
            }
            try {
                if(connection!=null) {connection.close();}
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar a conexão: " + e);
            }
        }        
    }
    
    public void apagarFilme(Filme filme) throws ExceptionDAO {
        
        String sql = "Delete From Filme where codFilme = ?";
        PreparedStatement pStatement = null;
        Connection connection = null;
        
        try {
            connection = new ConnectionMVC().getConnection();
            pStatement = connection.prepareStatement(sql);
            pStatement.setInt(1, filme.getCodFilme());
            pStatement.execute();
        
        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao apagar filme: " + e);
        } finally {
        
            try {
                if (pStatement != null) {pStatement.close();}
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar o Statement: " + e);
            } try {
                if (connection != null) {connection.close();}                
            } catch (SQLException e) {
                throw new ExceptionDAO ("Erro ao fechar a conexão: " + e);
            }
        }              
    }
}
