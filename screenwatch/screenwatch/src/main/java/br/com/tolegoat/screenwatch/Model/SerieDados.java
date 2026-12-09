package br.com.tolegoat.screenwatch.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SerieDados(
       @JsonAlias("Title") String titulo,
       @JsonAlias("totalSeasons") Integer totalTemporadas,
       @JsonAlias("imdbRating")  String avaliacao
                  ) {
}
