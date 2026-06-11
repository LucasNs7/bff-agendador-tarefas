package com.lucas.bffagendadortarefas.business.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AtualizacaoStatusDTO {

    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$",
            message = "Insira um id válido!"
    )
    private String id;

    @NotNull(message = "Status inválido! Use apenas: PENDENTE, ENVIADO ou CANCELADO.")
    @Schema(
            type = "string",
            allowableValues = {"PENDENTE", "NOTIFICADO", "CANCELADO"},
            example = "PENDENTE"
    )
    private String statusNotificacao;
}
