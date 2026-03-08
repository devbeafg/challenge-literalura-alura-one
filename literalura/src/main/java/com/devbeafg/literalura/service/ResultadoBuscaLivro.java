package com.devbeafg.literalura.service;

import com.devbeafg.literalura.domain.model.Livro;

public record ResultadoBuscaLivro(Livro livro, boolean jaExistia) {
}