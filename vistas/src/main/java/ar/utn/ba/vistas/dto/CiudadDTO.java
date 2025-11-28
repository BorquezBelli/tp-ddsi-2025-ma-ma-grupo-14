package ar.utn.ba.vistas.dto;

import lombok.Data;

@Data
public class CiudadDTO {
    private String nombre;
    private String georefId;
    private String georefMunicipio;
    private Double lat;
    private Double lon;
}
