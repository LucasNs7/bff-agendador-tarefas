package com.lucas.bffagendadortarefas.business.service;

import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import com.lucas.bffagendadortarefas.infra.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void enviaEmail(TarefaDTO tarefaDTO) {
        emailClient.enviarEmail(tarefaDTO);
    }
}
