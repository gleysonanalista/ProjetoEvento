package com.projeto.evento.controller;

import com.projeto.evento.dto.EventosDTO;
import com.projeto.evento.exception.ErroResponse;
import com.projeto.evento.service.EventosService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/eventos")
@Tag(
        name = "Eventos",
        description = "API responsável pelo gerenciamento de eventos"
)
// Respostas de erro comuns a todos os endpoints
@ApiResponses({
        @ApiResponse(
                responseCode = "400",
                description = "Requisição inválida",
                content = @Content(schema = @Schema(implementation = ErroResponse.class))
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Erro interno",
                content = @Content(schema = @Schema(implementation = ErroResponse.class))
        )
})
public class EventosController {

    private final EventosService eventosService;

    public EventosController(EventosService eventosService) {
        this.eventosService = eventosService;
    }

    @GetMapping
    @Operation(
            summary = "Listar eventos",
            description = "Retorna os eventos cadastrados com paginação."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de eventos retornada com sucesso")
    })
    public ResponseEntity<Page<EventosDTO>> listar(

            @Parameter(description = "Número da página (inicia em zero)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Quantidade de registros por página (máximo 100)", example = "10")
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Parâmetros de paginação inválidos."
            );
        }

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(eventosService.listar(pageable));
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar evento por ID",
            description = "Consulta um evento específico utilizando seu identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Evento encontrado",
                    content = @Content(schema = @Schema(implementation = EventosDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Evento não encontrado",
                    content = @Content(schema = @Schema(implementation = ErroResponse.class))
            )
    })
    public ResponseEntity<EventosDTO> buscarPorId(
            @Parameter(description = "ID do evento", example = "1")
            @PathVariable Long id) {

        return ResponseEntity.ok(eventosService.buscarPorId(id));
    }

    @PostMapping
    @Operation(
            summary = "Cadastrar evento",
            description = "Realiza o cadastro de um novo evento."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Evento cadastrado com sucesso",
                    content = @Content(schema = @Schema(implementation = EventosDTO.class))
            )
    })
    public ResponseEntity<EventosDTO> criar(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do evento para cadastro",
                    required = true
            )
            @Valid @RequestBody EventosDTO dto) {

        EventosDTO eventoCriado = eventosService.criar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(eventoCriado);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Atualizar evento",
            description = "Atualiza os dados de um evento existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Evento atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = EventosDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Evento não encontrado",
                    content = @Content(schema = @Schema(implementation = ErroResponse.class))
            )
    })
    public ResponseEntity<EventosDTO> atualizar(

            @Parameter(description = "ID do evento que será atualizado", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do evento",
                    required = true
            )
            @Valid @RequestBody EventosDTO dto) {

        return ResponseEntity.ok(
                eventosService.atualizar(id, dto)
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Excluir evento",
            description = "Remove um evento utilizando seu identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Evento excluído com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Evento não encontrado",
                    content = @Content(schema = @Schema(implementation = ErroResponse.class))
            )
    })
    public ResponseEntity<Void> excluir(

            @Parameter(description = "ID do evento que será excluído", example = "1")
            @PathVariable Long id) {

        eventosService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}