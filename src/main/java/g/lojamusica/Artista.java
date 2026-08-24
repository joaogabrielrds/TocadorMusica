/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica;

/**
 *
 * @author 13401739646
 */
public class Artista {

    //atributos
    int idArtista;
    String nome;
    String genero;
    
    public int getIdArtista() {
        return idArtista;
    }

    //métodos
    public void setIdArtista(int idArtista) {    
        this.idArtista = idArtista;
    }

    public void vizualizarDetalhes() {
        System.out.println("Artista: " + nome);
        System.out.println("Gênero: " + genero);
    }
        public void setNome(String nome){
            this.nome= nome;
        }
        public String getGenero(){
            return this.genero;
        }

    public String getNome() {
        return nome;
    }
        
        public void setGenero(String genero){
            this.genero = genero;
        }

    public void vizualizarListaMusicas() {
        System.out.println("Artista: " + nome);
        System.out.println("Genero: " + genero);

    }
    public String toString() {
        return this.nome;
    }
}
