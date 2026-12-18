package br.com.reinaldo.catalogo_service.domain;

import java.math.BigDecimal;

public record Produto(Long id, String nome, BigDecimal preco) {
    
}
