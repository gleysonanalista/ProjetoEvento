package com.projeto.evento.service;

import com.projeto.evento.dto.EventosDTO;
import com.projeto.evento.entity.Eventos;
import com.projeto.evento.repository.EventosRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventosServiceTest {

    @Mock
    private EventosRepository eventosRepository;

    @InjectMocks
    private EventosService eventosService;

    @Test
    @DisplayName("buscarPorId deve retornar o evento ativo quando o ID existir")
    void buscarPorId_quandoExiste_retornaEvento() {
        Eventos evento = new Eventos();
        evento.setTitulo("Show de Rock");
        evento.setDescricao("Festival de música");
        evento.setLocal("São Paulo");

        when(eventosRepository.findByIdAndAtivoTrue(1L)).thenReturn(Optional.of(evento));

        EventosDTO resultado = eventosService.buscarPorId(1L);

        assertEquals("Show de Rock", resultado.getTitulo());
        assertEquals("São Paulo", resultado.getLocal());
        verify(eventosRepository).findByIdAndAtivoTrue(1L);
    }

    @Test
    @DisplayName("buscarPorId deve lançar 404 quando o evento não existir ou estiver inativo")
    void buscarPorId_quandoNaoExiste_lancaNotFound() {
        when(eventosRepository.findByIdAndAtivoTrue(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> eventosService.buscarPorId(99L)
        );

        assertEquals(HttpStatus.NOT_FOUND.value(), ex.getStatusCode().value());
        assertEquals("Eventos não encontrado.", ex.getReason());
    }

    @Test
    @DisplayName("criar deve copiar os dados do DTO, salvar e retornar o DTO criado")
    void criar_salvaEventoERetornaDto() {
        EventosDTO entrada = mock(EventosDTO.class);
        when(entrada.getTitulo()).thenReturn("Workshop Java");
        when(entrada.getDescricao()).thenReturn("Introdução ao Spring");
        when(entrada.getLocal()).thenReturn("Online");

        // devolve a própria entidade recebida, simulando o save do JPA
        when(eventosRepository.save(any(Eventos.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EventosDTO resultado = eventosService.criar(entrada);

        ArgumentCaptor<Eventos> captor = ArgumentCaptor.forClass(Eventos.class);
        verify(eventosRepository).save(captor.capture());

        assertEquals("Workshop Java", captor.getValue().getTitulo());
        assertEquals("Online", captor.getValue().getLocal());
        assertEquals("Workshop Java", resultado.getTitulo());
    }

    @Test
    @DisplayName("excluir deve marcar o evento como inativo (soft delete)")
    void excluir_marcaEventoComoInativo() {
        Eventos evento = new Eventos();
        when(eventosRepository.findByIdAndAtivoTrue(1L)).thenReturn(Optional.of(evento));

        eventosService.excluir(1L);

        assertFalse(evento.getAtivo());
        verify(eventosRepository).save(evento);
    }
}