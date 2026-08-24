/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica;

/**
 *
 * @author 13401739646
 */
public class Playlist {

    //atributos
    private String nome;
   private Musica playlist[] = new Musica[10];

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Musica[] getPlaylist() {
        return playlist;
    }

    public void setPlaylist(Musica[] playlist) {
        this.playlist = playlist;
    }

    
    public boolean addMusica(Musica m) {
        for (int i = 0; i < 10; i++) {
            if (playlist[i] == null) {
                playlist[i] = m;
                return true;
            }
        }
        return false;
    }

    public boolean removerMusica(Musica m) {
        int i = 0;
        while (i < 10) {
            if (playlist[i] == m) {
                playlist[i] = null;
                return true;
            }
            i++;
        }
        return false;

    }

    public void tocar() {
        System.out.println("===PLAYLIST " + nome + "===");
        for (int i = 0; i < 10; i++) {
            System.out.println("Executando a música " + playlist[i].getTitulo());
    try{
        Thread.sleep(3000);
    } catch(InterruptedException ex){
        ex.printStackTrace();
    }
        }
    }
    public void exibir() {
        System.out.println("===PLAYLIST " + nome + "===");
        for (int i = 0; i < 10; i++) {
            System.out.println("Executando a música " + playlist[i].getTitulo());
    }
    
    }
}
