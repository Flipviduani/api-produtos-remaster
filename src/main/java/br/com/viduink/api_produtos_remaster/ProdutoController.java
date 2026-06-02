package br.com.viduink.api_produtos_remaster;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    @PostMapping("criar")
    public String criar() {
        return "Produto criado com sucesso!"; //To Do
    }

    @PutMapping("alterar")
    public String alterar() {
        return "Produto alterado com sucesso!"; //To Do
    }

    @DeleteMapping("excluir")
    public String excluir() {
        return "Produto excluído com sucesso!"; //To Do
    }

    @GetMapping("listar")
    public String listar() {
        return "Listagem de produtos obtida com sucesso!"; //To Do
    }
}