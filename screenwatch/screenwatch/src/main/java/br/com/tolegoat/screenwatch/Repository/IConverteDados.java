package br.com.tolegoat.screenwatch.Repository;

public interface IConverteDados {


   <T>T obterDados(String Json,Class<T> classe);


}
