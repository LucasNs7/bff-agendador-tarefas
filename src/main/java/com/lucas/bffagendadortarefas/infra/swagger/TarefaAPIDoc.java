package com.lucas.bffagendadortarefas.infra.swagger;

import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoStatusDTO;
import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoTarefaDTO;
import com.lucas.bffagendadortarefas.business.dto.input.TarefaDTORequest;
import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Tarefa", description = "Endpoints para gerenciamento de tarefas")
public interface TarefaAPIDoc {

    @PostMapping
    @Operation(summary = "Cria e salva uma nova tarefa", description = "Retorna a tarefa cadastrada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa criada com sucesso"),
            @ApiResponse(responseCode = "409", description = "Tarefa já cadastrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TarefaDTO> criarTarefa(@RequestBody @Valid TarefaDTORequest tarefaDTO,
                                          @RequestHeader(name = "Authorization", required = false) String token);

    @GetMapping
    @Operation(summary = "Busca todas as tarefas de um usuário pelo email", description = "Retorna uma lista de tarefas encontradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "404", description = "Tarefas não encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<List<TarefaDTO>> buscarTodasAsTarefasPorEmail(@RequestHeader(name = "Authorization", required = false) String token);

    @GetMapping("/event")
    @Operation(summary = "Busca uma tarefa pelo id da tarefa", description = "Retorna a tarefa encontrada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa encontrada"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TarefaDTO> buscarTarefaPorId(@RequestParam @Valid String id,
                                                @RequestHeader(name = "Authorization", required = false) String token);

    @GetMapping("/period")
    @Operation(summary = "Busca todas as tarefas de um usuário pelo período", description = "Retorna uma lista de tarefas encontradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "404", description = "Tarefas não encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<List<TarefaDTO>> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader(name = "Authorization", required = false) String token
    );

    @GetMapping("/date")
    @Operation(summary = "Busca todas as tarefas de um usuário daquela data específica", description = "Retorna uma lista de tarefas encontradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefas encontradas"),
            @ApiResponse(responseCode = "404", description = "Tarefas não encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<List<TarefaDTO>> buscarTarefasPorDataEvento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataEvento,
            @RequestHeader(name = "Authorization", required = false) String token
    );

    @PutMapping
    @Operation(summary = "Atualiza uma tarefa", description = "Retorna a tarefa atualizada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TarefaDTO> atualizarTarefa(@RequestParam @Valid String id,
                                              @RequestBody @Valid AtualizacaoTarefaDTO dto,
                                              @RequestHeader(name = "Authorization", required = false) String token);

    @PatchMapping("/status")
    @Operation(summary = "Atualiza o status de uma tarefa", description = "Retorna a tarefa atualizada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TarefaDTO> atualizarStatus(@RequestBody @Valid AtualizacaoStatusDTO dto,
                                              @RequestHeader(name = "Authorization", required = false) String token);

    @DeleteMapping
    @Operation(summary = "Deleta uma tarefa por id", description = "Retorna a tarefa deletada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TarefaDTO> deletarTarefaPorId(@RequestParam @Valid String id,
                                                 @RequestHeader(name = "Authorization", required = false) String token);

    @DeleteMapping("/period")
    @Operation(summary = "Deleta tarefas por período", description = "Retorna uma lista de tarefas deletadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefas deletadas com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefas não encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<List<TarefaDTO>> deletarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader(name = "Authorization", required = false) String token
    );

    @DeleteMapping("/date")
    @Operation(summary = "Deleta tarefas por data do evento", description = "Retorna uma lista de tarefas deletadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefas deletadas com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefas não encontradas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<List<TarefaDTO>> deletarTarefasPorDataEvento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataEvento,
            @RequestHeader(name = "Authorization", required = false) String token
    );
}
