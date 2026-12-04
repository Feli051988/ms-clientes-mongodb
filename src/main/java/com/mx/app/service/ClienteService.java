package com.mx.app.service;

import java.util.List;

import com.mx.app.dto.ClienteRequestDTO;
import com.mx.app.dto.ClienteResponseDTO;

public interface ClienteService {

	ClienteResponseDTO guardar(ClienteRequestDTO request);
	ClienteResponseDTO actualizar(String id,ClienteRequestDTO request);
	void eliminar(String id);
	
	ClienteResponseDTO buscar(String id);
	List<ClienteResponseDTO> listar();
}
