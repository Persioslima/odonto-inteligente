package com.odonto.inteligente.service;

import com.odonto.inteligente.entity.SequenciaEntity;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class SequenciaService {

    private final MongoTemplate mongoTemplate;

    public SequenciaService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public long gerarSequencia(String nomeSequencia) {

        var consulta = new Query(
                Criteria.where("_id").is(nomeSequencia)
        );

        var atualizacao = new Update().inc("valor", 1);

        var opcoes = FindAndModifyOptions.options()
                .returnNew(true)
                .upsert(true);

        var sequencia = mongoTemplate.findAndModify(
                consulta,
                atualizacao,
                opcoes,
                SequenciaEntity.class
        );

        if (sequencia == null) {
            throw new IllegalStateException(
                    "Erro ao gerar sequência: " + nomeSequencia
            );
        }

        return sequencia.getValor();
    }

    public void sincronizarSequencia(String nomeSequencia, long valorMinino) {

        var consulta = new Query(Criteria.where("_id").is(nomeSequencia));

        var atualizacao = new Update().max("valor", valorMinino);

        mongoTemplate.upsert(consulta, atualizacao, SequenciaEntity.class);
    }
}