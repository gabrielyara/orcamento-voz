package com.exemplo.orcamento;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.exemplo.orcamento.application.TransacaoService;
import com.exemplo.orcamento.domain.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class TransacaoServiceTest {
    private final TransacaoRepository repository = mock(TransacaoRepository.class);
    private final TransacaoService service = new TransacaoService(repository);

    @Test
    void somaOsGastos() {
        when(repository.findAll()).thenReturn(List.of(
                new Transacao("Almoço", new BigDecimal("30"), Categoria.ALIMENTACAO),
                new Transacao("Ônibus", new BigDecimal("6"), Categoria.TRANSPORTE)));
        assertEquals(new BigDecimal("36"), service.total(null));
    }

    @Test
    void rejeitaValorNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> service.registrar("Erro", new BigDecimal("-1"), Categoria.OUTROS));
    }
}
