package com.odonto.inteligente.service;

import com.odonto.inteligente.domain.PacienteDomain;
import com.odonto.inteligente.exception.LeituraRelatorioException;
import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class RelatorioService {

    public List<PacienteDomain> lerRelatorio(String caminhoRelatorio) {

        try (var leitor = new FileReader(
                caminhoRelatorio, StandardCharsets.UTF_8)) {

            return new CsvToBeanBuilder<PacienteDomain>(leitor)
                    .withType(PacienteDomain.class)
                    .withSeparator(',')
                    .build()
                    .parse();
        } catch (Exception e) {
            throw new LeituraRelatorioException(
                    "Erro ao ler relatório de pacientes!", e);
        }
    }

}
