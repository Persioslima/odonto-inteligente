package com.odonto.inteligente;

import com.odonto.inteligente.service.RelatorioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OdontoInteligenteApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				OdontoInteligenteApplication.class, args);
	}
}

