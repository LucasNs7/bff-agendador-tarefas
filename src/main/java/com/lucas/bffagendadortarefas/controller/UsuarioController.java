package com.lucas.bffagendadortarefas.controller;

import com.lucas.bffagendadortarefas.business.dto.both.UsuarioDTO;
import com.lucas.bffagendadortarefas.business.dto.input.*;
import com.lucas.bffagendadortarefas.business.dto.out.*;
import com.lucas.bffagendadortarefas.business.service.UsuarioService;
import com.lucas.bffagendadortarefas.infra.config.SecurityConfig;
import com.lucas.bffagendadortarefas.infra.swagger.UsuarioAPIDoc;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UsuarioController implements UsuarioAPIDoc {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioDTO> criarUsuario(@RequestBody @Valid UsuarioDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.criaUsuario(usuarioDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO) {
        return ResponseEntity.ok(usuarioService.autenticarUsuario(loginDTO));
    }

    @GetMapping
    public ResponseEntity<UsuarioDTO> buscarUsuarioPorEmail(@RequestParam("email") @Valid String email,
                                                            @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.buscaUsuarioPorEmail(email, token));
    }

    @DeleteMapping
    public ResponseEntity<UsuarioDTO> deletarUsuarioPorEmail(@RequestParam("email") @Valid String email,
                                                             @RequestHeader(name = "Authorization", required = false) String token) {
       return ResponseEntity.ok(usuarioService.deletaUsuarioPorEmail(email, token));
    }

    @PutMapping
    public ResponseEntity<UsuarioDTO> atualizarUsuario(@RequestBody @Valid AtualizacaoUsuarioDTO atualizacaoUsuarioDTO,
                                                       @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizarDadosUsuario(token, atualizacaoUsuarioDTO));
    }

    // ==> Endereco Section
    @PostMapping("/address")
    public ResponseEntity<EnderecoDTO> adicionarEndereco(@RequestBody @Valid EnderecoDTORequest enderecoDTO,
                                                         @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.adicionarEndereco(token, enderecoDTO));
    }

    @PutMapping("/address")
    public ResponseEntity<EnderecoDTO> atualizarEndereco(@RequestBody @Valid AtualizacaoEnderecoDTO atualizacaoEnderecoDTO,
                                                         @RequestParam("id") @Valid Long id,
                                                         @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizarEndereco(id, atualizacaoEnderecoDTO, token));
    }

    // ==> Telefone Section
    @PostMapping("/telephone")
    public ResponseEntity<TelefoneDTO> adicionarTelefone(@RequestBody @Valid TelefoneDTORequest telefoneDTO,
                                                         @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.adicionarTelefone(token, telefoneDTO));
    }

    @PutMapping("/telephone")
    public ResponseEntity<TelefoneDTO> atualizarTelefone(@RequestBody @Valid AtualizacaoTelefoneDTO atualizacaoTelefoneDTO,
                                                         @RequestParam("id") @Valid Long id,
                                                         @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizarTelefone(id, atualizacaoTelefoneDTO, token));
    }
}
