package com.idat.ec3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RepositorioDTO {
    private String nombre;
    private String descripcion;
    private String url;
    private String lenguaje;
}