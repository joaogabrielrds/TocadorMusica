/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g.lojamusica;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jão
 */
public class Album {
       
    
    private int idAlbum;
    private int tipo;
    private String capa;
    private String nome;
    private int idArtista;
    private List<Musica> faixas = new ArrayList<>();
    private int ano;

    public int getIdAlbum() {
        return idAlbum;
    }

    public void setId(int id) {
        this.idAlbum = idAlbum;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getCapa() {
        return capa;
    }

    public void setCapa(String capa) {
        this.capa = capa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdArtista() {
        return idArtista;
    }

    public void setIdArtista(int idArtista) {
        this.idArtista = idArtista;
    }

    public List<Musica> getFaixas() {
        return faixas;
    }

    public void setFaixas(List<Musica> faixas) {
        this.faixas = faixas;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
    

}
