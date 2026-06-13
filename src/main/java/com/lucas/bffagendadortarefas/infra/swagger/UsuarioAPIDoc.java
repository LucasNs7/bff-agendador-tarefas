package com.lucas.bffagendadortarefas.infra.swagger;

import com.lucas.bffagendadortarefas.business.dto.both.UsuarioDTO;
import com.lucas.bffagendadortarefas.business.dto.input.*;
import com.lucas.bffagendadortarefas.business.dto.out.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Usuário", description = "Endpoints para gerenciamento de usuários")
public interface UsuarioAPIDoc {

    @PostMapping
    @Operation(summary = "Cria e salva um novo usuário", description = "Retorna o usuário cadastrado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário criado com sucesso"),
            @ApiResponse(responseCode = "409", description = "Usuário já cadastrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<UsuarioDTO> criarUsuario(@RequestBody @Valid UsuarioDTO usuarioDTO);

    @PostMapping("/login")
    @Operation(summary = "Login de usuário", description = "Gera e retorna um JWT que permite logar na aplicação")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Logado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Credenciais inválidas"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<String> login(@RequestBody LoginDTO loginDTO);

    @GetMapping
    @Operation(summary = "Busca usuário por email", description = "Retorna as informações de um usuário")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Busca feita com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<UsuarioDTO> buscarUsuarioPorEmail(@RequestParam("email") @Valid String email,
                                                     @RequestHeader("Authorization") @Valid String token);

    @DeleteMapping
    @Operation(summary = "Deleta usuário por email", description = "Deleta o usuário e retorna as informações deletadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<UsuarioDTO> deletarUsuarioPorEmail(@RequestParam("email") @Valid String email,
                                                      @RequestHeader("Authorization") @Valid String token);

    @PutMapping
    @Operation(summary = "Atualiza informações do usuário", description = "Retorna as informações do usuário atualizadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Atualização feita com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<UsuarioDTO> atualizarUsuario(@RequestBody @Valid AtualizacaoUsuarioDTO atualizacaoUsuarioDTO,
                                                @RequestHeader("Authorization") @Valid String token);

    // ==> Endereco Section
    @PostMapping("/address")
    @Operation(summary = "Adiciona mais um endereço", description = "Retorna o endereço adicionado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Adição feita com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<EnderecoDTO> adicionarEndereco(@RequestBody @Valid EnderecoDTORequest enderecoDTO,
                                                  @RequestHeader("Authorization") @Valid String token);

    @PutMapping("/address")
    @Operation(summary = "Atualiza um endereço", description = "Retorna as informações atualizadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Atualização feita com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<EnderecoDTO> atualizarEndereco(@RequestBody @Valid AtualizacaoEnderecoDTO atualizacaoEnderecoDTO,
                                                  @RequestParam("id") @Valid Long id,
                                                  @RequestHeader("Authorization") @Valid String token);

    // ==> Telefone Section
    @PostMapping("/telephone")
    @Operation(summary = "Adiciona mais um telefone", description = "Retorna o telefone adicionado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Adição feita com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TelefoneDTO> adicionarTelefone(@RequestBody @Valid TelefoneDTORequest telefoneDTO,
                                                  @RequestHeader("Authorization") @Valid String token);

    @PutMapping("/telephone")
    @Operation(summary = "Atualiza um telefone", description = "Retorna as informações atualizadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Atualização feita com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro de servidor")
    })
    ResponseEntity<TelefoneDTO> atualizarTelefone(@RequestBody @Valid AtualizacaoTelefoneDTO atualizacaoTelefoneDTO,
                                                  @RequestParam("id") @Valid Long id,
                                                  @RequestHeader("Authorization") @Valid String token);
}
