/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica.dao;

import g.lojamusica.Conta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import g.lojamusica.Artista;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jão
 */
public class ArtistaDao {
    public boolean inserir(Artista a){
        //estabelecar a conexão com o BD
        //utilizar a interface Connection (java.sql)
        Connection conn = Conexao.getConexao();
        //INSTRUÇÃO SQL com parametros (?)
        String sql = "INSERT INTO artista(nome, genero) "
                + " VALUES(?, ?);";
       
        try{
             //utilizar o driver para criar um statement com o banco
             //necessário tratar exceções
            PreparedStatement pst = conn.prepareStatement(sql);
            //definir os parametros (?)
            pst.setString(1, a.getNome());
            pst.setString(2, a.getGenero());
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
     public List<Artista> listarTodos() {
        List<Artista> lista = new ArrayList<>();
        Connection conn = Conexao.getConexao();
        String sql = "SELECT * FROM artista ORDER BY nome ASC"; // Traz em ordem alfabética!

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Artista a = new Artista();
                // Substitua pelos nomes exatos das colunas do seu banco e atributos da classe
                a.setIdArtista(rs.getInt("idArtista")); 
                a.setNome(rs.getString("nome"));
                
                lista.add(a);
            }
            
            pst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

}
