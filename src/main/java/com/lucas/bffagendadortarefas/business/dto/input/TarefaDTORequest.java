package com.lucas.bffagendadortarefas.business.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TarefaDTORequest {

    @Size(min = 1, max = 200, message = "Nome da tarefa deve ter entre 1 e 200 caracteres!")
    @NotBlank(message = "Nome da tarefa é obrigatório!")
    private String nomeTarefa;

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres!")
    private String descricao;

    @JsonFormat(shape =  JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @NotNull(message = "Data do evento é obrigatória!")
    @FutureOrPresent(message = "Data do evento não pode ser no passado!")
    private LocalDateTime dataEvento;
}
