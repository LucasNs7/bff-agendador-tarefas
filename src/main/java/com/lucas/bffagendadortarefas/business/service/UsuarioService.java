package com.lucas.bffagendadortarefas.business.service;

import com.lucas.bffagendadortarefas.business.dto.both.UsuarioDTO;
import com.lucas.bffagendadortarefas.business.dto.input.*;
import com.lucas.bffagendadortarefas.business.dto.out.*;
import com.lucas.bffagendadortarefas.infra.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioDTO criaUsuario(@NonNull UsuarioDTO usuarioDTO) {
        return usuarioClient.criarUsuario(usuarioDTO);
    }

    public String autenticarUsuario(LoginDTO loginDTO) {
        return usuarioClient.login(loginDTO);
    }

    public UsuarioDTO buscaUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }

    public UsuarioDTO deletaUsuarioPorEmail(String email, String token) {
        return usuarioClient.deletarUsuarioPorEmail(email, token);
    }

    public UsuarioDTO atualizarDadosUsuario(String token, AtualizacaoUsuarioDTO atualizacaoUsuarioDTO) {
        return usuarioClient.atualizarUsuario(atualizacaoUsuarioDTO, token);
    }

    public EnderecoDTO atualizarEndereco(Long enderecoId, AtualizacaoEnderecoDTO atualizacaoEnderecoDTO,
                                         String token) {
        return usuarioClient.atualizarEndereco(atualizacaoEnderecoDTO, enderecoId, token);
    }

    public EnderecoDTO adicionarEndereco(String token, EnderecoDTORequest enderecoDTO) {
        return usuarioClient.adicionarEndereco(enderecoDTO, token);
    }

    public TelefoneDTO atualizarTelefone(Long telefoneId, AtualizacaoTelefoneDTO atualizacaoTelefoneDTO,
                                         String token) {
        return usuarioClient.atualizarTelefone(atualizacaoTelefoneDTO, telefoneId, token);
    }

    public TelefoneDTO adicionarTelefone(String token, TelefoneDTORequest telefoneDTO) {
        return usuarioClient.adicionarTelefone(telefoneDTO, token);
    }
}
