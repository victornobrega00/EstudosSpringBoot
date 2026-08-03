package com.victor.estudos;

import com.victor.estudos.model.DadosSeries;
import com.victor.estudos.model.DadosTemporadas;
import com.victor.estudos.model.SeriesInfo;
import com.victor.estudos.service.ConsumoApi;
import com.victor.estudos.service.ConvertorDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class EstudosApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(EstudosApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6bc417bf");
		System.out.println(json);
		ConvertorDados conversor = new ConvertorDados();
		SeriesInfo info = conversor.obterDados(json, SeriesInfo.class);
		System.out.println(info);
		json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&Season=1&episode=2&apikey=6bc417bf");
		DadosSeries dadosSeries = conversor.obterDados(json, DadosSeries.class);
		System.out.println(dadosSeries);

		List<DadosTemporadas> temporadas = new ArrayList<>();
		for (int i = 1; i < info.totalTemporadas(); i++) {
			json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&Season=1&episode="+ i + "&apikey=6bc417bf");
			DadosTemporadas dadosTemporadas = conversor.obterDados(json, DadosTemporadas.class);
			temporadas.add(dadosTemporadas);
		}
		temporadas.forEach(System.out::println);
	}
}
