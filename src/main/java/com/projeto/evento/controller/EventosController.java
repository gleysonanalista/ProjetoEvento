package com.projeto.evento.controller;

import com.projeto.evento.dto.EventosDTO;
import com.projeto.evento.service.EventosService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eventos")
public class EventosController {

    private final EventosService eventosService;

    public EventosController(EventosService EventosService) {
        this.eventosService = EventosService;
    }

    @GetMapping
    public ResponseEntity<Page<EventosDTO>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Parâmetros de paginação inválidos."
            );
        }

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(eventosService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventosDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                eventosService.buscarPorId(id)
        );
    }


    @PostMapping
    public ResponseEntity<EventosDTO> criar(
            @Valid @RequestBody EventosDTO dto) {

        EventosDTO eventoCriado = eventosService.criar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(eventoCriado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventosDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody EventosDTO dto) {

        return ResponseEntity.ok(
                eventosService.atualizar(id, dto)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        eventosService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}