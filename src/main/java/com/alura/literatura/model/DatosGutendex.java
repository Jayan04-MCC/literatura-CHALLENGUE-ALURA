package com.alura.literatura.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosGutendex(

        int count,
        String next,
        String previous,
        List<DatosLibro> results)
{


}
