package com.devbeafg.literalura.domain.repository;

import com.devbeafg.literalura.domain.model.Livro;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    Optional<Livro> findByTituloIgnoreCase(String titulo);

    @Query("""
           select l from Livro l
           left join fetch l.autores
           where upper(l.titulo) = upper(:titulo)
           """)
    Optional<Livro> findByTituloIgnoreCaseComAutores(@Param("titulo") String titulo);

    @EntityGraph(attributePaths = {"autores"})
    List<Livro> findAll();

    @Query("""
           select distinct l from Livro l
           join fetch l.autores a
           where lower(l.idioma) = lower(:idioma)
           """)
    List<Livro> buscarPorIdiomaComAutores(@Param("idioma") String idioma);
}