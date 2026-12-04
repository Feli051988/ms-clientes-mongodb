package com.mx.app.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.mx.app.document.Cliente;
import com.mx.app.dto.ClienteRequestDTO;
import com.mx.app.dto.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "edad", ignore = true)
	@Mapping(target = "fechaAlta", ignore = true)
	@Mapping(target = "fechaActualizacion", ignore = true)
	public Cliente toDocumento(ClienteRequestDTO request);

	public ClienteResponseDTO toResponse(Cliente cliente);
}
