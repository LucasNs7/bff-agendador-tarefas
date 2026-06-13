package com.lucas.bffagendadortarefas.business.service;

import com.lucas.bffagendadortarefas.business.dto.input.LoginDTO;
import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import com.lucas.bffagendadortarefas.business.mapper.AtualizacaoStatusMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronService {

    private final AtualizacaoStatusMapper atualizacaoStatusMapper;
    private final UsuarioService usuarioService;
    private final TarefaService tarefaService;
    private final EmailService emailService;

    @Value("${adm.email}")
    private String email;

    @Value("${adm.senha}")
    private String senha;

    private String serverLogin(LoginDTO dto) {
        return usuarioService.autenticarUsuario(dto);
    }

    private LoginDTO paraDTO() {
        return LoginDTO.builder()
                .email(email)
                .senha(senha)
                .build();
    }

    @Scheduled(cron = "${cron.time}")
    public void buscaTarefasProximas() {
        String token = serverLogin(paraDTO());
        LocalDateTime inicio = LocalDateTime.now().plusHours(1);
        LocalDateTime fim = LocalDateTime.now().plusHours(2);
        List<TarefaDTO> listaDeTarefas = tarefaService.buscarTarefasPorPeriodo(inicio, fim, token);

        listaDeTarefas.forEach(tarefaDTO -> {
            emailService.enviaEmail(tarefaDTO);
        });

        listaDeTarefas.stream()
                .map(atualizacaoStatusMapper::toAtualizacaoStatusDTO)
                .forEach(atualizacaoStatusDTO -> {
                    atualizacaoStatusDTO.setStatusNotificacao("NOTIFICADO");
                    tarefaService.atualizarStatus(atualizacaoStatusDTO, token);
                });
    }
}
