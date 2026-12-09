package br.com.tolegoat.screenwatch;

import br.com.tolegoat.screenwatch.Model.EpDados;
import br.com.tolegoat.screenwatch.Model.FilmeDados;
import br.com.tolegoat.screenwatch.Model.SerieDados;
import br.com.tolegoat.screenwatch.Model.TempDados;
import br.com.tolegoat.screenwatch.Services.ConsumirApi;
import br.com.tolegoat.screenwatch.Services.ConverteDados;
import br.com.tolegoat.screenwatch.main.Main;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ScreenwatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenwatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Main main = new Main();
		main.exibirMenu();

//		Scanner sc = new Scanner(System.in);
//		String nome;
//		System.out.println("Digite o filme que deseja ver: ");
//		nome = sc.nextLine();
//
//
//		ConverteDados conversor = new ConverteDados();
//		SerieDados dados = conversor.obterDados(json,SerieDados.class);
//		System.out.println(dados);
//		json = consumirApi.obterDados("https://www.omdbapi.com/?t="+ nome.replace( " ", "+")+"&season=1&episode=2&apikey=6585022c");
//		EpDados eps = conversor.obterDados(json,EpDados.class);
//		System.out.println(eps);
//		List<TempDados> temporadas = new ArrayList<>();
//
//		for(int i = 1 ; i<= dados.totalTemporadas();i++){
//			json = consumirApi.obterDados("https://www.omdbapi.com/?t="+ nome.replace( " ", "+")+"&season="+i+"&apikey=6585022c");
//			TempDados dadosTemp = conversor.obterDados(json,TempDados.class);
//			temporadas.add(dadosTemp);
//		}
//		for(var n: temporadas){
//			System.out.println(n);
//		}
//



	}
}
