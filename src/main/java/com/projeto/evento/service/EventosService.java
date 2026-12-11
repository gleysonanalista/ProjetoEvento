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

        Eventos Eventos = buscarEventosAtivo(id);

        return converterParaDTO(Eventos);
    }

    @Transactional
    public EventosDTO criar(EventosDTO dto) {

        Eventos Eventos = new Eventos();

        Eventos.setTitulo(dto.getTitulo());
        Eventos.setDescricao(dto.getDescricao());
        Eventos.setDataHora(dto.getDataHora());
        Eventos.setLocal(dto.getLocal());

        Eventos EventosSalvo = EventosRepository.save(Eventos);

        return converterParaDTO(EventosSalvo);
    }

    @Transactional
    public EventosDTO atualizar(Long id, EventosDTO dto) {

        Eventos Eventos = buscarEventosAtivo(id);

        Eventos.setTitulo(dto.getTitulo());
        Eventos.setDescricao(dto.getDescricao());
        Eventos.setDataHora(dto.getDataHora());
        Eventos.setLocal(dto.getLocal());

        Eventos EventosAtualizado = EventosRepository.save(Eventos);

        return converterParaDTO(EventosAtualizado);
    }
    @Transactional
    public void excluir(Long id) {

        Eventos Eventos = buscarEventosAtivo(id);
        EventosRepository.save(Eventos);
    }

    private Eventos buscarEventosAtivo(Long id) {

        return EventosRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Eventos não encontrado."
                ));
    }

    private EventosDTO converterParaDTO(Eventos Eventos) {

        return new EventosDTO(
                Eventos.getId(),
                Eventos.getTitulo(),
                Eventos.getDescricao(),
                Eventos.getDataHora(),
                Eventos.getLocal()
        );
    }
}