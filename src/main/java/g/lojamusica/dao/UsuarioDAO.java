/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica.dao;
import g.lojamusica.Conta;
import g.lojamusica.testegui.view.TelaReproducao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jão
 */
public class UsuarioDAO {
    
    public boolean inserir(Conta c){
        //estabelecar a conexão com o BD
        //utilizar a interface Connection (java.sql)
        Connection conn = Conexao.getConexao();
        //INSTRUÇÃO SQL com parametros (?)
        String sql = "INSERT INTO login(usuario, senha) "
                + " VALUES(?, ?);";
       
        try{
             //utilizar o driver para criar um statement com o banco
             //necessário tratar exceções
            PreparedStatement pst = conn.prepareStatement(sql);
            //definir os parametros (?)
            pst.setString(1, c.getUsuario());
            pst.setString(2, c.getSenha());
            //executar a instrução no banco
            pst.executeUpdate();
            
            //fechar as portas com o banco
            pst.close();
            conn.close();
            
            return true;
        
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        
        return false;
    
    }
    
    public boolean validarLogin(String usuario, String senha){
        Connection conn = Conexao.getConexao(); 
        
        String sql = "SELECT * FROM login WHERE usuario = ? AND senha = ? ";
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, usuario);
            pst.setString(2, senha);
            
            ResultSet rs = pst.executeQuery();
            
            // Se o rs.next() for verdadeiro, significa que ele encontrou o usuário no banco!
            boolean loginValido = rs.next(); 
            
            // Fechando as portas por educação
            pst.close();
            conn.close();
            
            return loginValido;
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        // Se der algum erro de banco, não deixa entrar
        return false; 
    
        
        
    }
    
    //método que pesquisa todos os pilotos no BD
    //retorna uma lista de pilotos (java.util.List (collecions)
    public List<Conta> pesquisarTodos(){
        //estabelecer conexão com BD
        Connection conn = Conexao.getConexao();
        //instrução sql
        String sql = "SELECT * from login;";
        
        //criação do statement e execução da query 
        //pst é um objeto que "transita" entre BD e Java
        try{
            PreparedStatement pst = conn.prepareStatement(sql);
            //criar um objeto ResultSet = conjunto que recebe o 
            //retorno de um select. Esse retorno é uma "string gigante"
            //que representa a tabela do workbench
            ResultSet rs = pst.executeQuery();
            //criar uma list de retorno
            List<Conta> lista = new ArrayList<Conta>();            
            //tratar o retorno do select (banco)
            while(rs.next()){
                //só para imprimir o retorno - desnecessároia
                System.out.println("Id - " + rs.getInt(1));
                System.out.println("Usuario - " + rs.getString(2));
                System.out.println("Senha - " + rs.getString(3));
                
                //tratar o retorno do SQL para montar objetos e add na lista
                Conta c = new Conta();
                c.setIdUser(rs.getInt(1));
                c.setUsuario(rs.getString(2));
                c.setSenha(rs.getString(3));
                lista.add(c);
            }
            //devolve a lista com os pilotos
            return lista;
        
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return null;
    }
    
    public List<Conta> pesquisarPorUsuario(String user){
        Connection conn = Conexao.getConexao();
        //instrução sql com parametro (?)
        String sql = "SELECT * FROM login WHERE login.usuario LIKE ? ;";
        
        try{
            PreparedStatement pst = conn.prepareStatement(sql);
            //definir os parametros (?)
            pst.setString(1, "%"+ user + "%");
            
            ResultSet rs = pst.executeQuery();            
            List<Conta> lista = new ArrayList<Conta>();            
            while(rs.next()){
                Conta c = new Conta();
                c.setIdUser(rs.getInt(1));
                c.setUsuario(rs.getString(2));
                c.setSenha(rs.getString(3));
                lista.add(c);
            }
            
            pst.close();
            return lista;                 
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return null;        
    }
    
    public void alterar(Conta c){
        Connection conn = Conexao.getConexao();
        String sql = "UPDATE login SET usuario = ?, senha = ? "
                + " WHERE idUser = ?;";
        
        try{
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, c.getIdUser());
            pst.setString(2, c.getUsuario());
            pst.setString(3, c.getSenha());
            
            pst.executeUpdate();
            
            pst.close();
            conn.close();            
            
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        
    }
    
    public boolean excluir(int id){        
        Connection conn = Conexao.getConexao();
        String sql = "DELETE FROM login WHERE idUser = ?;";        
        try{
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
            return true;            
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return false;
        
    }
    
    

}