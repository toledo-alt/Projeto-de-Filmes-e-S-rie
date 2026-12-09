package br.com.tolegoat.screenwatch.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EpDados(@JsonAlias("Title") String titulo,
                      @JsonAlias("Released") String dataLancamento,
                      @JsonAlias("Episode") Integer numero,
                      @JsonAlias("imdbRating") String avaliacao
) {
}
