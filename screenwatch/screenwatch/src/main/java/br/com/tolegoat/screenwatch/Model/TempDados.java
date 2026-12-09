package br.com.tolegoat.screenwatch.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TempDados(@JsonAlias("Season") Integer numero,
                        @JsonAlias("Episodes") List<EpDados> episodios) {
}
