package com.lucas.bffagendadortarefas.business.service;

import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoStatusDTO;
import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoTarefaDTO;
import com.lucas.bffagendadortarefas.business.dto.input.TarefaDTORequest;
import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import com.lucas.bffagendadortarefas.infra.client.TarefaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaClient tarefaClient;

    public TarefaDTO criarTarefa(String token, TarefaDTORequest tarefaDTO) {
        return tarefaClient.criarTarefa(tarefaDTO, token);
    }

    public List<TarefaDTO> buscarTodasAsTarefasPorEmail(String token) {
        return tarefaClient.buscarTodasAsTarefasPorEmail(token);
    }

    public TarefaDTO buscarTarefaPorId(String id, String token) {
        return tarefaClient.buscarTarefaPorId(id,  token);
    }

    public List<TarefaDTO> buscarTarefasPorPeriodo(LocalDateTime inicio, LocalDateTime fim,
                                                   String token) {
        return tarefaClient.buscarTarefasPorPeriodo(inicio, fim, token);
    }

    public List<TarefaDTO> buscarTarefasPorDataEvento(LocalDateTime dataEvento, String token) {
        return tarefaClient.buscarTarefasPorDataEvento(dataEvento, token);
    }

    public TarefaDTO atualizarTarefa(String id, AtualizacaoTarefaDTO dto, String token) {
        return  tarefaClient.atualizarTarefa(id, dto, token);
    }

    public TarefaDTO atualizarStatus(AtualizacaoStatusDTO dto, String token) {
        return tarefaClient.atualizarStatus(dto, token);
    }

    public TarefaDTO deletarTarefaPorId(String id, String token) {
        return tarefaClient.deletarTarefaPorId(id, token);
    }

    public List<TarefaDTO> deletarTarefasPorPeriodo(LocalDateTime inicio, LocalDateTime fim, String token) {
        return tarefaClient.deletarTarefasPorPeriodo(inicio, fim, token);
    }

    public List<TarefaDTO> deletarTarefasPorDataEvento(LocalDateTime dataEvento,  String token) {
        return tarefaClient.deletarTarefasPorDataEvento(dataEvento, token);
    }
}
