package br.com.reinaldo.catalogo_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.reinaldo.catalogo_service.domain.Produto;
import br.com.reinaldo.catalogo_service.service.ProdutoService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;



@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;



    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<Produto> listar(){
        return produtoService.listar();

    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id){  
       return produtoService.buscarPorId(id).map(produto -> ResponseEntity.ok(produto))
       .orElseGet(() -> ResponseEntity.notFound().build());
    }


 
    
}
