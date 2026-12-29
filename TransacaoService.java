package com.exemplo.orcamento.application;

import com.exemplo.orcamento.domain.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TransacaoService {
    private final TransacaoRepository repository;

    public TransacaoService(TransacaoRepository repository) {
        this.repository = repository;
    }

    public Transacao registrar(String descricao, BigDecimal valor, Categoria categoria) {
        return repository.save(new Transacao(descricao, valor, categoria));
    }

    public List<Transacao> listar(Categoria categoria) {
        return categoria == null ? repository.findAll() : repository.findByCategoria(categoria);
    }

    public BigDecimal total(Categoria categoria) {
        return listar(categoria).stream()
                .map(Transacao::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
