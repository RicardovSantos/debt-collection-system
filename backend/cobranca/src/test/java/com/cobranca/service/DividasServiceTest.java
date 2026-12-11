package com.cobranca.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cobranca.exception.ResourceNotFoundException;
import com.cobranca.model.Dividas;
import com.cobranca.repository.DividasRepository;

@ExtendWith(MockitoExtension.class)
class DividasServiceTest {

    @Mock
    private DividasRepository dividasRepository;

    @InjectMocks
    private DividasService dividasService;

    @Test
    void buscarDividaPorId_retornaDivida_quandoEncontrada() {
        Dividas divida = new Dividas();
        when(dividasRepository.findById(1L)).thenReturn(Optional.of(divida));

        Dividas resultado = dividasService.buscarDividaPorId(1L);

        assertThat(resultado).isSameAs(divida);
    }

    @Test
    void buscarDividaPorId_lancaExcecao_quandoNaoEncontrada() {
        when(dividasRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> dividasService.buscarDividaPorId(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void listarDividas_retornaLista() {
        when(dividasRepository.findAll()).thenReturn(List.of(new Dividas(), new Dividas()));

        List<Dividas> resultado = dividasService.listarDividas();

        assertThat(resultado).hasSize(2);
    }

    @Test
    void excluirDivida_chamaRepositorio() {
        dividasService.excluirDivida(1L);

        verify(dividasRepository).deleteById(1L);
    }

    @Test
    void salvarDividas_retornaDividaSalva() {
        Dividas divida = new Dividas();
        when(dividasRepository.save(divida)).thenReturn(divida);

        Dividas resultado = dividasService.salvarDividas(divida);

        assertThat(resultado).isSameAs(divida);
        verify(dividasRepository).save(divida);
    }
}
