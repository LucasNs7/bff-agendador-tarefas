package com.lucas.bffagendadortarefas.infra.client;

import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoStatusDTO;
import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoTarefaDTO;
import com.lucas.bffagendadortarefas.business.dto.input.TarefaDTORequest;
import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TarefaClient {

    @PostMapping
    TarefaDTO criarTarefa(@RequestBody @Valid TarefaDTORequest tarefaDTO,
                          @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefaDTO> buscarTodasAsTarefasPorEmail(@RequestHeader("Authorization") String token);

    @GetMapping("/event")
    TarefaDTO buscarTarefaPorId(@RequestParam @Valid String id,
                                @RequestHeader("Authorization") String token);

    @GetMapping("/period")
    List<TarefaDTO> buscarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader("Authorization") String token
    );

    @GetMapping("/date")
    List<TarefaDTO> buscarTarefasPorDataEvento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataEvento,
            @RequestHeader("Authorization") String token
    );

    @PutMapping
    TarefaDTO atualizarTarefa(@RequestParam @Valid String id,
                              @RequestBody @Valid AtualizacaoTarefaDTO dto,
                              @RequestHeader("Authorization") String token);

    @PatchMapping("/status")
    TarefaDTO atualizarStatus(@RequestBody @Valid AtualizacaoStatusDTO dto,
                              @RequestHeader("Authorization") String token);

    @DeleteMapping
    TarefaDTO deletarTarefaPorId(@RequestParam @Valid String id,
                                 @RequestHeader("Authorization") String token);

    @DeleteMapping("/period")
    List<TarefaDTO> deletarTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader("Authorization") String token
    );

    @DeleteMapping("/date")
    List<TarefaDTO> deletarTarefasPorDataEvento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataEvento,
            @RequestHeader("Authorization") String token
    );
}
