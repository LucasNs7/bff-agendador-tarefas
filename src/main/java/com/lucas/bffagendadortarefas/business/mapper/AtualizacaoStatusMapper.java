package com.lucas.bffagendadortarefas.business.mapper;

import com.lucas.bffagendadortarefas.business.dto.input.AtualizacaoStatusDTO;
import com.lucas.bffagendadortarefas.business.dto.out.TarefaDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AtualizacaoStatusMapper {

    AtualizacaoStatusDTO toAtualizacaoStatusDTO(TarefaDTO dto);
}
