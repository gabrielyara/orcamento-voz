package com.exemplo.orcamento.domain;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findByCategoria(Categoria categoria);
}
