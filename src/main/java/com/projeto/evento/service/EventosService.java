package com.projeto.evento.service;

import com.projeto.evento.dto.EventosDTO;
import com.projeto.evento.entity.Eventos;
import com.projeto.evento.repository.EventosRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EventosService {

    private final EventosRepository EventosRepository;

    public EventosService(EventosRepository EventosRepository) {
        this.EventosRepository = EventosRepository;
    }

    @Transactional(readOnly = true)
    public Page<EventosDTO> listar(Pageable pageable) {

        return EventosRepository.findByAtivoTrue(pageable)
                .map(this::converterParaDTO);
    }

    @Transactional(readOnly = true)
    public EventosDTO buscarPorId(Long id) {

        Eventos eventos = buscarEventosAtivo(id);

        return converterParaDTO(eventos);
    }

    @Transactional
    public EventosDTO criar(EventosDTO dto) {

        Eventos eventos = new Eventos();

        eventos.setTitulo(dto.getTitulo());
        eventos.setDescricao(dto.getDescricao());
        eventos.setDataHora(dto.getDataHora());
        eventos.setLocal(dto.getLocal());

        Eventos eventosSalvo = EventosRepository.save(eventos);

        return converterParaDTO(eventosSalvo);
    }

    @Transactional
    public EventosDTO atualizar(Long id, EventosDTO dto) {

        Eventos eventos = buscarEventosAtivo(id);

        eventos.setTitulo(dto.getTitulo());
        eventos.setDescricao(dto.getDescricao());
        eventos.setDataHora(dto.getDataHora());
        eventos.setLocal(dto.getLocal());

        Eventos EventosAtualizado = EventosRepository.save(eventos);

        return converterParaDTO(EventosAtualizado);
    }
    @Transactional
    public void excluir(Long id) {

        Eventos eventos = buscarEventosAtivo(id);
        eventos.setAtivo(false);
        EventosRepository.save(eventos);
    }

    private Eventos buscarEventosAtivo(Long id) {

        return EventosRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Eventos não encontrado."
                ));
    }

    private EventosDTO converterParaDTO(Eventos eventos) {

        return new EventosDTO(
                eventos.getId(),
                eventos.getTitulo(),
                eventos.getDescricao(),
                eventos.getDataHora(),
                eventos.getLocal()
        );
    }
}