/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica.dao;

import g.lojamusica.Album;
import g.lojamusica.Artista;
import g.lojamusica.Musica;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Jão
 */
public class AlbumDao {
   /* public boolean inserir(Album a){
        //estabelecar a conexão com o BD
        //utilizar a interface Connection (java.sql)
        Connection conn = Conexao.getConexao();
        //INSTRUÇÃO SQL com parametros (?)
        String sql = "INSERT INTO album(tipo, capa, nome, idArtista, faixas, ano) "
                + " VALUES(?, ?, ?, ?, ?);";
       
        try{
             //utilizar o driver para criar um statement com o banco
             //necessário tratar exceções
            PreparedStatement pst = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
            //definir os parametros (?)
            pst.setString(1, a.getTipo());
            pst.setString(2, a.getCapa());
            pst.setInt(3, a.getNome());
            pst.setInt(4, a.getIdArtista());
            pst.setInt(5, a.getAno());
            
            
            
            //executar a instrução no banco
            pst.executeUpdate();
            
            
            
            java.sql.ResultSet rs = pst.getGeneratedKeys();
        int idMusicaGerado = 0;
        if (rs.next()) {
            idMusicaGerado = rs.getInt(1); 
        }
        
        
        
        
        
        
        // 3. O INSERT na tabela ponte para CADA artista da lista
        String sqlPonte = "INSERT INTO musica_album(idAlbum, idAGlobal) VALUES (?, ?);";
        PreparedStatement pstPonte = conn.prepareStatement(sqlPonte);
        
        for (Musica m : a.getFaixas()) {
            pstPonte.setInt(1, idMusicaGerado);
            pstPonte.setInt(2, a.getIdAlbum());
            pstPonte.executeUpdate(); // Executa o insert para cada parceiro!
        }
        
        
        pstPonte.close();
        conn.close();
       
            
            return true;
        
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        
        return false;
    
    }
    */
    public boolean inserirPosi(Musica m){
        Connection conn = Conexao.getConexao();
        try{
        String sqlPosi = "INSERT INTO musica(idPosicao) VALUES(?)";
        PreparedStatement pstPosi = conn.prepareStatement(sqlPosi, java.sql.Statement.RETURN_GENERATED_KEYS);
        
        pstPosi.setInt(1, m.getIdPosicao());
        
        pstPosi.executeUpdate();
        pstPosi.close();
        conn.close();
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return false;
    }
}
