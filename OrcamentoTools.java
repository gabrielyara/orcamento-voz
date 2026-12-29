package com.exemplo.orcamento.ai;

import com.exemplo.orcamento.application.TransacaoService;
import com.exemplo.orcamento.domain.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/** Funções reais da aplicação que o modelo pode acionar. */
@Component
public class OrcamentoTools {
    private final TransacaoService service;

    public OrcamentoTools(TransacaoService service) {
        this.service = service;
    }

    @Tool(description = "Registra um gasto no orçamento")
    public Transacao registrarGasto(@ToolParam(description = "Descrição curta") String descricao,
                                    @ToolParam(description = "Valor em reais") BigDecimal valor,
                                    Categoria categoria) {
        return service.registrar(descricao, valor, categoria);
    }

    @Tool(description = "Lista os gastos de uma categoria")
    public List<Transacao> listarGastos(Categoria categoria) {
        return service.listar(categoria);
    }

    @Tool(description = "Soma todos os gastos registrados")
    public BigDecimal totalGeral() {
        return service.total(null);
    }

    @Tool(description = "Soma os gastos de uma categoria")
    public BigDecimal totalPorCategoria(Categoria categoria) {
        return service.total(categoria);
    }
}
