package com.odonto.inteligente.repository;

import com.odonto.inteligente.entity.PacienteEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PacienteRepository extends MongoRepository<PacienteEntity, String> {
}
