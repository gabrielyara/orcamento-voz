package com.exemplo.orcamento.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Transacao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private BigDecimal valor;
    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    private LocalDate data;

    protected Transacao() {}

    public Transacao(String descricao, BigDecimal valor, Categoria categoria) {
        if (descricao == null || descricao.isBlank() || categoria == null
                || valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("Informe descrição, categoria e valor positivo");
        }
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
        this.data = LocalDate.now();
    }

    public Long getId() { return id; }
    public String getDescricao() { return descricao; }
    public BigDecimal getValor() { return valor; }
    public Categoria getCategoria() { return categoria; }
    public LocalDate getData() { return data; }
}
