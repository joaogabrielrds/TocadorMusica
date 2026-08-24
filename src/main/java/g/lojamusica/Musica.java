/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica;

/**
 *
 * @author 13401739646
 */
import java.io.FileInputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import java.net.URL;
import javax.sound.sampled.Clip;
import com.mpatric.mp3agic.Mp3File;
import java.util.ArrayList;
import java.util.List;
import javazoom.jl.player.Player;
public class Musica {
    
    //Atributos
   private int idGlobal;
   private int idAlbum;
   private int idPosicao;
   private  String titulo;
   private List<Artista> artistas = new ArrayList<>();
   private String arquivo;
   private int duracao; //em segundos
   private int previaIn;
   private int previaOut;
   private String canva;
   private String letra;

    public List<Artista> getArtistas() {
        return artistas;
    }

    public int getIdPosicao() {
        return idPosicao;
    }

    public void setIdPosicao(int idPosicao) {
        this.idPosicao = idPosicao;
    }

    public void setArtistas(List<Artista> artistas) {
        this.artistas = artistas;
    }

    public void addArtista(Artista a) {
        this.artistas.add(a);
    }
   
    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public int getPreviaIn() {
        return previaIn;
    }

    public void setPreviaIn(int previaIn) {
        this.previaIn = previaIn;
    }

    public int getPreviaOut() {
        return PreviaOut;
    }

    public void setPreviaOut(int PreviaOut) {
        this.PreviaOut = PreviaOut;
    }
   private int PreviaOut;
   private String genero;
   private String album;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
     public String getAlbum() {
        return album;
    }

    public void setAlbum(String titulo) {
        this.album = album;
    }

    public int getIdGlobal() {
        return idGlobal;
    }

    public void setIdGlobal(int idGlobal) {
        this.idGlobal = idGlobal;
    }

    public int getIdAlbum() {
        return idAlbum;
    }

    public void setIdAlbum(int idAlbum) {
        this.idAlbum = idAlbum;
    }

    public String getCanva() {
        return canva;
    }

    public void setCanva(String canva) {
        this.canva = canva;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }
    
   
   
    
    //Métodos
    public void Reproduzir(String arquivo){
        try {
            
            FileInputStream arq = new FileInputStream(arquivo);
            
            Player reprodutor = new Player(arq);
                    
                    reprodutor.play();
            
        } catch (Exception e) {
            System.out.println("Erro ao tocar a música: " + e.getMessage());
        }
    
    }
    public boolean addEmPlaylist(String playlist){
        System.out.println("Adicionar em " + playlist);
        return true;
    }
    
    public void pesquisar(){
        //to do
    }
    
    //Construtores
    public Musica(String t, List<Artista> a, int d, String g, String ab){
        this.artistas = a;
        this.duracao = d;
        this.titulo = t;
        this.genero = g;
        this.album = ab;
    }
    
    public Musica(String titulo){
        this.titulo = titulo;
        
       
        
    }
    
    public void Duracao(String arquivo) {
        try {
            //Carrega o arquivo
            Mp3File mp3file = new Mp3File(arquivo);
            
            //Atribui a duração em segundos a uma variável do tipo long
            long totalSegundos = mp3file.getLengthInSeconds();
            this.duracao = (int) totalSegundos;
            
            // 3. Exemplo: Guardar numa variável String formatada como "03:45"
            
            long minutos = totalSegundos / 60;
            long segundosRestantes = totalSegundos % 60;
            String duracaoFormatada = String.format("%02d:%02d", minutos, segundosRestantes);
            
            
            
        } catch (Exception e) {
            System.out.println("Erro ao ler a duração do arquivo: " + e.getMessage());
        }
    }

    public Musica(){
        
    }
    /* @Override
    public String toString(){
        return "MÚSICA" + titulo + "ARTISTA" + artista.nome + "GÊNERO" + genero + "DURAÇÃO" + duracao + "ALBUM" + album;
    }
*/
}
