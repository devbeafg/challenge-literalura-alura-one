package com.devbeafg.literalura.console;

import com.devbeafg.literalura.domain.model.Autor;
import com.devbeafg.literalura.domain.model.Livro;
import com.devbeafg.literalura.service.CatalogoService;
import com.devbeafg.literalura.service.ResultadoBuscaLivro;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

@Component
public class Biblioteca {

    private final CatalogoService catalogoService;
    private final Scanner scanner = new Scanner(System.in);

    public Biblioteca(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("""
                    \n-------------------- LITERALURA --------------------
                    ------------------Seja bem-vindo(a)-----------------
                      
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma
                    0 - Sair
                    """);

            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> buscarLivro();
                case 2 -> listarLivros();
                case 3 -> listarAutores();
                case 4 -> listarAutoresVivos();
                case 5 -> listarPorIdioma();
                case 0 -> System.out.println("Obrigada por utilizar o LITERALURA :) Até mais!");
                default -> System.out.println("Opção inválida! Insira uma opção de 0 a 5.");
            }
        }
    }

    private void buscarLivro() {
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine().trim();

        try {
            Optional<ResultadoBuscaLivro> resultado = catalogoService.buscarRegistrarLivroPorTitulo(titulo);

            if (resultado.isEmpty()) {
                System.out.println("Nenhum livro encontrado na API para esse título.");
                return;
            }

            ResultadoBuscaLivro dados = resultado.get();

            if (dados.jaExistia()) {
                System.out.println("\nO livro já existe no banco de dados.");
            } else {
                System.out.println("\nLivro adicionado ao banco de dados.");
            }

            imprimirLivro(dados.livro());

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void listarLivros() {
        List<Livro> livros = catalogoService.listarLivrosRegistrados();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado ainda.");
            return;
        }

        System.out.println("\nLivros registrados:");
        livros.forEach(this::imprimirLivro);
    }

    private void listarAutores() {
        List<Autor> autores = catalogoService.listarAutoresRegistrados();

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado ainda.");
            return;
        }

        System.out.println("\nAutores registrados:");
        autores.forEach(this::imprimirAutor);
    }

    private void listarAutoresVivos() {
        System.out.print("Digite o ano: ");
        int ano = lerInteiro();

        List<Autor> autores = catalogoService.listarAutoresVivosNoAno(ano);

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor encontrado como vivo nesse ano.");
            return;
        }

        System.out.println("\nAutores vivos em " + ano + ":");
        autores.forEach(this::imprimirAutor);
    }

    private void listarPorIdioma() {
        System.out.println("""
                \nEscolha um idioma:
                1 - es
                2 - en
                3 - fr
                4 - pt
                """);
        System.out.print("Opção: ");
        int op = lerInteiro();

        String idioma = switch (op) {
            case 1 -> "es";
            case 2 -> "en";
            case 3 -> "fr";
            case 4 -> "pt";
            default -> null;
        };

        if (idioma == null) {
            System.out.println("Idioma inválido.");
            return;
        }

        List<Livro> livros = catalogoService.listarLivrosPorIdioma(idioma);

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado com esse idioma.");
            return;
        }

        System.out.println("\nLivros no idioma '" + idioma + "':");
        livros.forEach(this::imprimirLivro);
    }

    private void imprimirLivro(Livro livro) {
        String autores = livro.getAutores().isEmpty()
                ? "Livro desconhecido"
                : livro.getAutores().stream().map(Autor::getNome).collect(Collectors.joining(", "));

        System.out.println("""
                -------------------------
                Título: %s
                Autor(es): %s
                Idioma: %s
                Downloads: %d
                """.formatted(
                livro.getTitulo(),
                autores,
                livro.getIdioma(),
                livro.getNumeroDownloads() == null ? 0 : livro.getNumeroDownloads()
        ));
    }

    private void imprimirAutor(Autor autor) {
        String livros = autor.getLivros().isEmpty()
                ? "Nenhum autor encontrado!"
                : autor.getLivros().stream().map(Livro::getTitulo).collect(Collectors.joining(" | "));

        System.out.println("""
                -------------------------
                Autor: %s
                Nascimento: %s
                Falecimento: %s
                Livros: %s
                """.formatted(
                autor.getNome(),
                autor.getAnoNascimento() == null ? "?" : autor.getAnoNascimento(),
                autor.getAnoFalecimento() == null ? "?" : autor.getAnoFalecimento(),
                livros
        ));
    }

    private int lerInteiro() {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite um número: ");
            }
        }
    }
}