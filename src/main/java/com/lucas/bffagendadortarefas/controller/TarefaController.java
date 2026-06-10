package com.lucas.bffagendadortarefas.controller;

import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoStatusDTO;
import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoTarefaDTO;
import com.lucas.bffagendadortarefas.business.dto.input.TarefaDTORequest;
import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import com.lucas.bffagendadortarefas.business.service.TarefaService;
import com.lucas.bffagendadortarefas.infra.config.SecurityConfig;
import com.lucas.bffagendadortarefas.infra.swagger.TarefaAPIDoc;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/task")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefaController implements TarefaAPIDoc {

    private final TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaDTO> criarTarefa(@RequestBody @Valid TarefaDTORequest tarefaDTO,
                                                 @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefaService.criarTarefa(token, tarefaDTO));
    }

    @GetMapping
    public ResponseEntity<List<TarefaDTO>> buscarTodasAsTarefasPorEmail(@RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefaService.buscarTodasAsTarefasPorEmail(token));
    }

    @GetMapping("/event")
    public ResponseEntity<TarefaDTO> buscarTarefaPorId(@RequestParam @Valid String id,
                                                       @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefaService.buscarTarefaPorId(id,token));
    }

    @GetMapping("/period")
    public ResponseEntity<List<TarefaDTO>> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader(name = "Authorization", required = false) String token
    ) {
        return ResponseEntity.ok(tarefaService.buscarTarefasPorPeriodo(inicio, fim, token));
    }

    @GetMapping("/date")
    public ResponseEntity<List<TarefaDTO>> buscarTarefasPorDataEvento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataEvento,
            @RequestHeader(name = "Authorization", required = false) String token
    ){
        return ResponseEntity.ok(tarefaService.buscarTarefasPorDataEvento(dataEvento, token));
    }

    @PutMapping
    public ResponseEntity<TarefaDTO> atualizarTarefa(@RequestParam @Valid String id,
                                             @RequestBody @Valid AtualizacaoTarefaDTO dto,
                                             @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefaService.atualizarTarefa(id, dto, token));
    }

    @PatchMapping("/status")
    public ResponseEntity<TarefaDTO> atualizarStatus(@RequestBody @Valid AtualizacaoStatusDTO dto,
                                                     @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(tarefaService.atualizarStatus(dto, token));
    }

    @DeleteMapping
    public ResponseEntity<TarefaDTO> deletarTarefaPorId(@RequestParam @Valid String id,
                                                        @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefaService.deletarTarefaPorId(id, token));
    }

    @DeleteMapping("/period")
    public ResponseEntity<List<TarefaDTO>> deletarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader(name = "Authorization", required = false) String token
    ){
        return ResponseEntity.ok(tarefaService.deletarTarefasPorPeriodo(inicio, fim, token));
    }

    @DeleteMapping("/date")
    public ResponseEntity<List<TarefaDTO>> deletarTarefasPorDataEvento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataEvento,
            @RequestHeader(name = "Authorization", required = false) String token
    ){
        return ResponseEntity.ok(tarefaService.deletarTarefasPorDataEvento(dataEvento, token));
    }
}
