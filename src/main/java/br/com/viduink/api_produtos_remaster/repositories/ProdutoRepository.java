package br.com.viduink.api_produtos_remaster.repositories;

import br.com.viduink.api_produtos_remaster.entities.Produto;
import br.com.viduink.api_produtos_remaster.factories.ConnectionFactory;

import java.util.ArrayList;
import java.util.List;

public class ProdutoRepository {

    //Método para inserir um produto na tabela do banco de Dados:

    public void inserir(Produto produto) throws Exception {

        //Abrir conexão com o banco de Dados
        var factory = new ConnectionFactory();
        var connection = factory.getConnection();

        //Executar o comando SQL para inserir um registro na tabela de produtos
        var statement = connection.prepareStatement("""
            insert into produtos(nome, descricao, preco, quantidade)
            values (?, ?, ?, ?)
            """);

        statement.setString(1, produto.getNome());
        statement.setString(2, produto.getDescricao());
        statement.setDouble(3, produto.getPreco());
        statement.setInt(4, produto.getQuantidade());
        statement.execute();

        //Fechar a conexão com o banco de Dados:
        connection.close();
    }

    //Método para retornar uma lista com produtos ativos do banco de Dados e filtrando pelo nome do produto:
    public List<Produto> obterPorNome(String nome) throws Exception {
        var factory = new ConnectionFactory();
        var connection = factory.getConnection();

        var statement = connection.prepareStatement("""
                select id, nome, descricao, preco, quantidade
                from produtos where nome ilike ?
                order by nome
                """);

        statement.setString(1, "%" + nome + "%");
        var result =  statement.executeQuery();

        var lista = new ArrayList<Produto>(); //Lista de produtos vazia

        while (result.next()) { //Lendo cada produto obtido do banco de Dados

            var produto = new Produto(); //Criando uma intância do produto

            produto.setId(result.getInt("id"));
            produto.setNome(result.getString("nome"));
            produto.setDescricao(result.getString("descricao"));
            produto.setPreco(result.getDouble("preco"));
            produto.setQuantidade(result.getInt("quantidade"));

            lista.add(produto); //Adicionando o produto na lista
        }

        connection.close();
        return lista;
    }
}
