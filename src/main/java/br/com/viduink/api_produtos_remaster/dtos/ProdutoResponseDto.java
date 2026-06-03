package br.com.viduink.api_produtos_remaster.dtos;

public record ProdutoResponseDto(
        Integer id,
        String nome,
        String descricao,
        Double preco,
        Integer quantidade,
        Double total

) {
}
