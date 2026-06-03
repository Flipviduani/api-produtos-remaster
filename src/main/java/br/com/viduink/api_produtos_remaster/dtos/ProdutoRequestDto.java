package br.com.viduink.api_produtos_remaster.dtos;

public record ProdutoRequestDto(
        String nome,
        String descricao,
        Double preco,
        Integer quantidade
) {
}
