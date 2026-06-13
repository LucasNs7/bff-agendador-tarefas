package com.lucas.bffagendadortarefas.infra.client;

import com.lucas.bffagendadortarefas.business.dto.both.UsuarioDTO;
import com.lucas.bffagendadortarefas.business.dto.input.*;
import com.lucas.bffagendadortarefas.business.dto.out.*;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @PostMapping
    UsuarioDTO criarUsuario(@RequestBody @Valid UsuarioDTO usuarioDTO);

    @PostMapping("/login")
    String login(@RequestBody LoginDTO loginDTO);

    @GetMapping
    UsuarioDTO buscarUsuarioPorEmail(@RequestParam("email") @Valid String email,
                                     @RequestHeader("Authorization")  String token);

    @DeleteMapping
    UsuarioDTO deletarUsuarioPorEmail(@RequestParam("email") @Valid String email,
                                @RequestHeader("Authorization") @Valid String token);

    @PutMapping
    UsuarioDTO atualizarUsuario(@RequestBody @Valid AtualizacaoUsuarioDTO atualizacaoUsuarioDTO,
                                @RequestHeader("Authorization") @Valid String token);

    // ==> Endereco Section
    @PostMapping("/address")
    EnderecoDTO adicionarEndereco(@RequestBody @Valid EnderecoDTORequest enderecoDTO,
                                  @RequestHeader("Authorization")  @Valid String token);

    @PutMapping("/address")
    EnderecoDTO atualizarEndereco(@RequestBody @Valid AtualizacaoEnderecoDTO atualizacaoEnderecoDTO,
                                  @RequestParam("id") @Valid Long id,
                                  @RequestHeader("Authorization") @Valid String token);

    // ==> Telefone Section
    @PostMapping("/telephone")
    TelefoneDTO adicionarTelefone(@RequestBody @Valid TelefoneDTORequest telefoneDTO,
                                  @RequestHeader("Authorization") @Valid String token);

    @PutMapping("/telephone")
    TelefoneDTO atualizarTelefone(@RequestBody @Valid AtualizacaoTelefoneDTO atualizacaoTelefoneDTO,
                                  @RequestParam("id") @Valid Long id,
                                  @RequestHeader("Authorization") @Valid String token);
}
