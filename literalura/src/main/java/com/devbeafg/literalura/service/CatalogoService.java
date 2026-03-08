package com.devbeafg.literalura.service;

import com.devbeafg.literalura.domain.model.Autor;
import com.devbeafg.literalura.domain.model.Livro;
import com.devbeafg.literalura.domain.repository.AutorRepository;
import com.devbeafg.literalura.domain.repository.LivroRepository;
import com.devbeafg.literalura.infra.dto.AutorAPI;
import com.devbeafg.literalura.infra.dto.GutendexResponse;
import com.devbeafg.literalura.infra.dto.LivroAPI;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService {

    private final ConectaAPI conectaAPI;
    private final ConverteDados converteDados;
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public CatalogoService(ConectaAPI conectaAPI,
                           ConverteDados converteDados,
                           LivroRepository livroRepository,
                           AutorRepository autorRepository) {
        this.conectaAPI = conectaAPI;
        this.converteDados = converteDados;
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional
    public Optional<ResultadoBuscaLivro> buscarRegistrarLivroPorTitulo(String tituloDigitado) {

        String url = "https://gutendex.com/books/?search=" +
                URLEncoder.encode(tituloDigitado, StandardCharsets.UTF_8);

        String json = conectaAPI.obterDados(url);
        GutendexResponse response = converteDados.obterDados(json, GutendexResponse.class);

        if (response == null || response.results() == null || response.results().isEmpty()) {
            return Optional.empty();
        }

        LivroAPI livroAPI = response.results().get(0);

        Optional<Livro> livroExistente = livroRepository.findByTituloIgnoreCaseComAutores(livroAPI.title());

        if (livroExistente.isPresent()) {
            return Optional.of(new ResultadoBuscaLivro(livroExistente.get(), true));
        }

        try {
            String idioma = (livroAPI.languages() != null && !livroAPI.languages().isEmpty())
                    ? livroAPI.languages().get(0)
                    : "desconhecido";

            Integer downloads = livroAPI.downloadCount() != null ? livroAPI.downloadCount() : 0;

            Livro livro = new Livro(livroAPI.title(), idioma, downloads);

            if (livroAPI.authors() != null) {
                for (AutorAPI autorAPI : livroAPI.authors()) {

                    if (autorAPI.name() == null || autorAPI.name().isBlank()) continue;

                    Autor autor = autorRepository.findByNomeIgnoreCase(autorAPI.name())
                            .orElseGet(() -> autorRepository.save(
                                    new Autor(
                                            autorAPI.name(),
                                            autorAPI.birthYear(),
                                            autorAPI.deathYear()
                                    )
                            ));

                    livro.adicionarAutor(autor);
                }
            }

            Livro livroSalvo = livroRepository.save(livro);
            return Optional.of(new ResultadoBuscaLivro(livroSalvo, false));

        } catch (Exception e) {
            throw new RuntimeException("Por um erro de registro, o livro não pôde ser adicionado.", e);
        }
    }
    @Transactional(readOnly = true)
    public List<Livro> listarLivrosRegistrados() {
        return livroRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Autor> listarAutoresRegistrados() {
        return autorRepository.listarAutoresComLivros();
    }

    @Transactional(readOnly = true)
    public List<Autor> listarAutoresVivosNoAno(int ano) {
        return autorRepository.autoresVivosNoAno(ano);
    }

    @Transactional(readOnly = true)
    public List<Livro> listarLivrosPorIdioma(String idioma) {
        return livroRepository.buscarPorIdiomaComAutores(idioma);
    }
}