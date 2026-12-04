package com.mx.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.mx.app.document.Cliente;

public interface ClienteRepository extends MongoRepository<Cliente, String>{

}
