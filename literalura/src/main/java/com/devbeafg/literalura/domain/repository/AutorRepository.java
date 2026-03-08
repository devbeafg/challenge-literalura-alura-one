package com.devbeafg.literalura.domain.repository;

import com.devbeafg.literalura.domain.model.Autor;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optional<Autor> findByNomeIgnoreCase(String nome);

    @Query("select distinct a from Autor a left join fetch a.livros l")
    List<Autor> listarAutoresComLivros();

    @Query("""
           select distinct a from Autor a
           left join fetch a.livros l
           where (a.anoNascimento is null or a.anoNascimento <= :ano)
             and (a.anoFalecimento is null or a.anoFalecimento >= :ano)
           """)
    List<Autor> autoresVivosNoAno(@Param("ano") int ano);
}