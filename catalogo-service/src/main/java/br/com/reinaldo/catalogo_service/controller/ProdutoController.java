package br.com.reinaldo.catalogo_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.reinaldo.catalogo_service.domain.Produto;

import java.math.BigDecimal;
import java.util.List;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @GetMapping
    public List<Produto> listar() {
        return List.of(
            new Produto(1L, "Teclado", new BigDecimal("349.00")),
            new Produto(2L, "Mouse", new BigDecimal("129.00")),
            new Produto(3L, "Monitor", new BigDecimal("1499.00"))
        );

    }
    
}
