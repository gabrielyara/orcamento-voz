package com.exemplo.orcamento.web;

import com.exemplo.orcamento.application.TransacaoService;
import com.exemplo.orcamento.domain.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {
    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    public record NovaTransacao(String descricao, BigDecimal valor, Categoria categoria) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transacao criar(@RequestBody NovaTransacao nova) {
        return service.registrar(nova.descricao(), nova.valor(), nova.categoria());
    }

    @GetMapping
    public List<Transacao> listar(@RequestParam(required = false) Categoria categoria) {
        return service.listar(categoria);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String erro(IllegalArgumentException e) {
        return e.getMessage();
    }
}
