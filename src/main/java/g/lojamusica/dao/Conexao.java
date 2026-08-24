/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica.dao;

/**
 *
 * @author Jão
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    public static Connection getConexao(){
        String driver = "com.mysql.cj.jdbc.Driver";//tradutor
        String url = "jdbc:mysql://localhost:3306/tocamusica";
        String usuario = "root";
        String senha = "";
        
        try{
            System.out.println("Carregando o driver...");
            //garantia de acesso ao driver / dependencia
            Class.forName(driver);
            System.out.println("Driver carregado com sucesso!");
            //estabelcer a conexão - Manager é um gerente do driver
            System.out.println("Estabelecendo conexão com MySQL...");
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexão estabelecida com sucesso...");
            return conexao;            
        }catch(ClassNotFoundException ex){
            ex.printStackTrace();
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return null;
    }
    
    public static void main(String[] args) {
        Connection conn = Conexao.getConexao();
        System.out.println(conn);
        
    }
    
    
}

