package com.devbeafg.literalura.domain.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "livros",
        uniqueConstraints = @UniqueConstraint(name = "uk_livro_titulo", columnNames = {"titulo"}))
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String idioma;
    private Integer numeroDownloads;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "livros_autores",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private Set<Autor> autores = new HashSet<>();

    public Livro() {}

    public Livro(String titulo, String idioma, Integer numeroDownloads) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.numeroDownloads = numeroDownloads;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
    public Integer getNumeroDownloads() { return numeroDownloads; }
    public Set<Autor> getAutores() { return autores; }

    public void adicionarAutor(Autor autor) {
        autores.add(autor);
        autor.adicionarLivro(this);
    }
}