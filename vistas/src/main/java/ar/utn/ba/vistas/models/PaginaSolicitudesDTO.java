package ar.utn.ba.vistas.models;

import ar.utn.ba.vistas.dto.SolicitudListadaDTO;

import java.util.List;

public class PaginaSolicitudesDTO {
    private List<SolicitudListadaDTO> solicitudes;
    private int pagina;
    private int totalPaginas;
}