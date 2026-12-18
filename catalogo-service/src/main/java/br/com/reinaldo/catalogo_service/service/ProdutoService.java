package br.com.reinaldo.catalogo_service.service;

import org.springframework.stereotype.Service;
import br.com.reinaldo.catalogo_service.domain.Produto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProdutoService {
    
    private final Map<Long, Produto> produtos = new ConcurrentHashMap<>();
    private final AtomicLong sequencia = new AtomicLong();

    public ProdutoService() {
        adicionar("Teclado", new BigDecimal("349.90"));
        adicionar("Mouse", new BigDecimal("129.90"));
        adicionar("Monitor", new BigDecimal("1499.00"));
    }

    public List<Produto> listar() {
        return List.copyOf(produtos.values());
    }

    public Optional<Produto> buscarPorId(Long id) {                          // (4)
        return Optional.ofNullable(produtos.get(id));
    }

    private void adicionar(String nome, BigDecimal preco) {
        Long id = sequencia.incrementAndGet();
        produtos.put(id, new Produto(id, nome, preco));
    }
}

