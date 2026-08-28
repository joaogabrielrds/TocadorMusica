/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica.dao;
import g.lojamusica.Musica;
import g.lojamusica.Artista;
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



public class MusicaDao {
    
    public boolean inserir(Musica m){
        //estabelecar a conexão com o BD
        //utilizar a interface Connection (java.sql)
        Connection conn = Conexao.getConexao();
        //INSTRUÇÃO SQL com parametros (?)
        String sql = "INSERT INTO musica(titulo, arquivo, duracao, previaIn, previaOut, canva) "
                + " VALUES(?, ?, ?, ?, ?, ?);";
       
        try{
             //utilizar o driver para criar um statement com o banco
             //necessário tratar exceções
            PreparedStatement pst = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
            //definir os parametros (?)
            pst.setString(1, m.getTitulo());
            pst.setString(2, m.getArquivo());
            pst.setInt(3, m.getDuracao());
            pst.setInt(4, m.getPreviaIn());
            pst.setInt(5, m.getPreviaOut());
            if (m.getCanva() == null || m.getCanva().isEmpty()) {
                pst.setString(6, ""); 
            } else {
                pst.setString(6, m.getCanva());
            }
            
            
            //executar a instrução no banco
            pst.executeUpdate();
            
            
            
            java.sql.ResultSet rs = pst.getGeneratedKeys();
        int idMusicaGerado = 0;
        if (rs.next()) {
            idMusicaGerado = rs.getInt(1); 
        }
        
        
        
        
        
        
        // 3. O INSERT na tabela ponte para CADA artista da lista
        String sqlPonte = "INSERT INTO musica_artista(idGlobal, idArtista) VALUES (?, ?);";
        PreparedStatement pstPonte = conn.prepareStatement(sqlPonte);
        
        for (Artista a : m.getArtistas()) {
            pstPonte.setInt(1, idMusicaGerado);
            pstPonte.setInt(2, a.getIdArtista());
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
    private List<Artista> buscarArtistasDaMusica(int idMusica, Connection conn) {
        List<Artista> listaDeArtistas = new ArrayList<>();
        
        // O INNER JOIN cruza as informações da tabela ponte com a tabela de artistas
        String sql = "SELECT a.idArtista, a.nome FROM artista a "
                   + "INNER JOIN musica_artista ma ON a.idArtista = ma.id_artista "
                   + "WHERE ma.id_musica = ?";
                   
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, idMusica); // Filtra os artistas só para a música atual do loop
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()) {
                Artista art = new Artista();
                art.setIdArtista(rs.getInt("idArtista"));
                art.setNome(rs.getString("nome"));
                // Se tiver mais colunas do artista (como foto, bio), pode adicionar aqui!
                
                listaDeArtistas.add(art);
            }
            
            pst.close();
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar artistas da música: " + idMusica);
            ex.printStackTrace();
        }
        
        return listaDeArtistas;
    }
    public List<Musica> pesquisar(){
        //estabelecer conexão com BD
        Connection conn = Conexao.getConexao();
        //instrução sql
        String sql = "SELECT * from musica;";
        
        //criação do statement e execução da query 
        //pst é um objeto que "transita" entre BD e Java
        try{
            PreparedStatement pst = conn.prepareStatement(sql);
            //criar um objeto ResultSet = conjunto que recebe o 
            //retorno de um select. Esse retorno é uma "string gigante"
            //que representa a tabela do workbench
            ResultSet rs = pst.executeQuery();
            //criar uma list de retorno
            List<Musica> lista = new ArrayList<Musica>();            
            //tratar o retorno do select (banco)
            while(rs.next()){
                //só para imprimir o retorno - desnecessároia
                System.out.println("Id - " + rs.getInt("idGlobal"));
                System.out.println("Título - " + rs.getString("titulo"));
                
                
                //tratar o retorno do SQL para montar objetos e add na lista
                Musica m = new Musica();
                m.setIdGlobal(rs.getInt("idGlobal"));
                m.setTitulo(rs.getString("titulo"));
                List<Artista> artistasDestaMusica = buscarArtistasDaMusica(m.getIdGlobal(), conn);
                m.setArtistas(artistasDestaMusica); 
                
                lista.add(m);
            }
            //devolve a lista com os pilotos
            return lista;
        
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return null;
    }
    public boolean editarPosicao(Musica m){
    Connection conn = Conexao.getConexao(); 
    String sql = "UPDATE musica SET idPosicao = ? WHERE idGlobal = ? ";
    
    try{
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, m.getIdPosicao());
        pst.setInt(2, m.getIdGlobal());
        
        pst.executeUpdate();
        
        pst.close();
        conn.close();
        
        return true;
    }catch(SQLException ex){
        ex.printStackTrace();
    }
    
    return false;
}
   
  
    

}

