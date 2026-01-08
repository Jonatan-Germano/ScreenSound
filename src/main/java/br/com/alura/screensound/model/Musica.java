package br.com.alura.screensound.model;

import jakarta.persistence.*;

@Entity
@Table(name = "musicas")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nome;

//    @Column(unique = true)
//    private String album;

    @ManyToOne
    private Artista artista;

    public Musica() {}

    public Musica(String nome) {
        this.nome = nome;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    @Override
    public String toString() {
        return "Musica: " + nome +
                ", artista: " + artista + '\'';
    }
}
