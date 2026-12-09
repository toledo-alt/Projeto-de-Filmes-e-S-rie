package br.com.tolegoat.screenwatch.main;

import br.com.tolegoat.screenwatch.Services.ConsumirApi;

import java.util.Scanner;

public class Main {
    private Scanner sc = new Scanner(System.in);
    private  final String ENDERECO = "http://www.omdbapi.com/?t=";
    private final String APIKEY =   "&apikey=3d852435";
    private ConsumirApi consumirApi = new ConsumirApi();



    public void exibirMenu(){
        System.out.println("Digite o nome da Série que deseja procurar: ");
        var nomeSerie  = sc.nextLine();
        String endereco = ENDERECO +nomeSerie.replace(" ","+") + APIKEY;
        String json = consumirApi.obterDados(endereco);
        System.out.println(json);




    }



}
